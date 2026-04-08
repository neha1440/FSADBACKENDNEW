package com.fsad.platform.dto;

import com.fsad.platform.entity.enums.EventCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class EventDtos {
    public record EventRequest(
            @NotBlank String title,
            @NotBlank String instructor,
            @NotNull EventCategory category,
            @NotNull LocalDate eventDate,
            @NotNull LocalTime eventTime,
            @NotNull Integer durationMinutes,
            @NotBlank String streamUrl,
            String description
    ) {}

    public record ResourceRequest(
            @NotBlank String title,
            @NotBlank String type,
            @NotBlank String link
    ) {}

    public record ResourceResponse(Long id, String title, String type, String link) {}

    public record EventResponse(
            Long id,
            String title,
            String instructor,
            String category,
            LocalDate eventDate,
            LocalTime eventTime,
            Integer durationMinutes,
            String streamUrl,
            String description,
            List<String> attendees,
            List<ResourceResponse> resources
    ) {}
}
