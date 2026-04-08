package com.fsad.platform.repo;

import com.fsad.platform.entity.EventResource;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventResourceRepository extends JpaRepository<EventResource, Long> {
    List<EventResource> findByEventId(Long eventId);
}
