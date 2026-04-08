package com.fsad.platform.repo;

import com.fsad.platform.entity.AppUser;
import com.fsad.platform.entity.EventRegistration;
import com.fsad.platform.entity.LearningEvent;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {
    Optional<EventRegistration> findByEventAndUser(LearningEvent event, AppUser user);
    List<EventRegistration> findByUserId(Long userId);
    List<EventRegistration> findByEventId(Long eventId);
}
