package com.example.lms.repository;

import com.example.lms.entity.LessonCompletion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonCompletionRepository extends JpaRepository<LessonCompletion, Long> {
    long countByUserIdAndCourseId(Long userId, Long courseId);
    boolean existsByUserIdAndCourseIdAndLessonId(Long userId, Long courseId, Long lessonId);
}
