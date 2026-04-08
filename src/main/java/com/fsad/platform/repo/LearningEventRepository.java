package com.fsad.platform.repo;

import com.fsad.platform.entity.LearningEvent;
import com.fsad.platform.entity.enums.EventCategory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LearningEventRepository extends JpaRepository<LearningEvent, Long> {
    List<LearningEvent> findByCategoryOrderByEventDateAscEventTimeAsc(EventCategory category);
    List<LearningEvent> findAllByOrderByEventDateAscEventTimeAsc();
}
