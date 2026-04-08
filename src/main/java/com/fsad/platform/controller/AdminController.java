package com.fsad.platform.controller;

import com.fsad.platform.dto.EventDtos;
import com.fsad.platform.service.PlatformService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final PlatformService platformService;

    public AdminController(PlatformService platformService) {
        this.platformService = platformService;
    }

    @PostMapping("/events")
    public EventDtos.EventResponse createEvent(@Valid @RequestBody EventDtos.EventRequest request) {
        return platformService.createEvent(request);
    }
}
