package com.fsad.platform.controller;

import com.fsad.platform.dto.EventDtos;
import com.fsad.platform.entity.enums.EventCategory;
import com.fsad.platform.service.PlatformService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final PlatformService platformService;

    public EventController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @GetMapping
    public List<EventDtos.EventResponse> listEvents(@RequestParam(required = false) EventCategory category) {
        return platformService.listEvents(category);
    }

    @PostMapping("/{eventId}/register")
    public EventDtos.EventResponse register(@PathVariable Long eventId, @RequestParam Long userId) {
        return platformService.register(eventId, userId);
    }

    @GetMapping("/my-learning")
    public List<EventDtos.EventResponse> myLearning(@RequestParam Long userId) {
        return platformService.myLearning(userId);
    }

    @PostMapping("/{eventId}/resources")
    public EventDtos.ResourceResponse addResource(
            @PathVariable Long eventId,
            @Valid @RequestBody EventDtos.ResourceRequest request
    ) {
        return platformService.addResource(eventId, request);
    }
}
