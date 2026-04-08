package com.fsad.platform.service;

import com.fsad.platform.dto.AuthDtos;
import com.fsad.platform.dto.EventDtos;
import com.fsad.platform.entity.AppUser;
import com.fsad.platform.entity.EventRegistration;
import com.fsad.platform.entity.EventResource;
import com.fsad.platform.entity.LearningEvent;
import com.fsad.platform.entity.enums.EventCategory;
import com.fsad.platform.entity.enums.Role;
import com.fsad.platform.repo.AppUserRepository;
import com.fsad.platform.repo.EventRegistrationRepository;
import com.fsad.platform.repo.EventResourceRepository;
import com.fsad.platform.repo.LearningEventRepository;
import jakarta.persistence.EntityNotFoundException;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlatformService {
    private final AppUserRepository userRepository;
    private final LearningEventRepository eventRepository;
    private final EventRegistrationRepository registrationRepository;
    private final EventResourceRepository resourceRepository;

    public PlatformService(
            AppUserRepository userRepository,
            LearningEventRepository eventRepository,
            EventRegistrationRepository registrationRepository,
            EventResourceRepository resourceRepository
    ) {
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
        this.resourceRepository = resourceRepository;
    }

    @Transactional
    public AuthDtos.UserResponse signUp(AuthDtos.SignUpRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Account already exists for this email");
        }
        AppUser user = new AppUser();
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPassword(request.password().trim());
        user.setRole(request.role() == null ? Role.USER : request.role());
        user = userRepository.save(user);
        return toUserResponse(user);
    }

    public AuthDtos.UserResponse signIn(AuthDtos.SignInRequest request) {
        AppUser user = userRepository.findByEmail(request.email().trim().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        if (!user.getPassword().equals(request.password())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return toUserResponse(user);
    }

    public List<EventDtos.EventResponse> listEvents(EventCategory category) {
        List<LearningEvent> events = category == null
                ? eventRepository.findAllByOrderByEventDateAscEventTimeAsc()
                : eventRepository.findByCategoryOrderByEventDateAscEventTimeAsc(category);
        return events.stream().map(this::toEventResponse).toList();
    }

    @Transactional
    public EventDtos.EventResponse createEvent(EventDtos.EventRequest request) {
        LearningEvent event = new LearningEvent();
        event.setTitle(request.title().trim());
        event.setInstructor(request.instructor().trim());
        event.setCategory(request.category());
        event.setEventDate(request.eventDate());
        event.setEventTime(request.eventTime());
        event.setDurationMinutes(request.durationMinutes());
        event.setStreamUrl(request.streamUrl().trim());
        event.setDescription(request.description() == null ? "" : request.description().trim());
        return toEventResponse(eventRepository.save(event));
    }

    @Transactional
    public EventDtos.EventResponse register(Long eventId, Long userId) {
        LearningEvent event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Event not found"));
        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        registrationRepository.findByEventAndUser(event, user).ifPresent(existing -> {
            throw new IllegalArgumentException("User already registered for this event");
        });
        EventRegistration registration = new EventRegistration();
        registration.setEvent(event);
        registration.setUser(user);
        registration.setRegisteredAt(LocalDateTime.now());
        registrationRepository.save(registration);
        return toEventResponse(event);
    }

    @Transactional
    public EventDtos.ResourceResponse addResource(Long eventId, EventDtos.ResourceRequest request) {
        LearningEvent event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EntityNotFoundException("Event not found"));
        EventResource resource = new EventResource();
        resource.setEvent(event);
        resource.setTitle(request.title().trim());
        resource.setType(request.type().trim());
        resource.setLink(request.link().trim());
        resource = resourceRepository.save(resource);
        return new EventDtos.ResourceResponse(resource.getId(), resource.getTitle(), resource.getType(), resource.getLink());
    }

    public List<EventDtos.EventResponse> myLearning(Long userId) {
        List<Long> eventIds = registrationRepository.findByUserId(userId).stream()
                .map(item -> item.getEvent().getId())
                .distinct()
                .toList();
        return eventRepository.findAllById(eventIds).stream()
                .sorted(Comparator.comparing(LearningEvent::getEventDate).thenComparing(LearningEvent::getEventTime))
                .map(this::toEventResponse)
                .toList();
    }

    private AuthDtos.UserResponse toUserResponse(AppUser user) {
        return new AuthDtos.UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole().name());
    }

    private EventDtos.EventResponse toEventResponse(LearningEvent event) {
        List<String> attendees = registrationRepository.findByEventId(event.getId()).stream()
                .map(item -> item.getUser().getName())
                .toList();
        List<EventDtos.ResourceResponse> resources = resourceRepository.findByEventId(event.getId()).stream()
                .map(item -> new EventDtos.ResourceResponse(item.getId(), item.getTitle(), item.getType(), item.getLink()))
                .toList();
        return new EventDtos.EventResponse(
                event.getId(),
                event.getTitle(),
                event.getInstructor(),
                event.getCategory().name(),
                event.getEventDate(),
                event.getEventTime(),
                event.getDurationMinutes(),
                event.getStreamUrl(),
                event.getDescription(),
                attendees,
                resources
        );
    }
}
