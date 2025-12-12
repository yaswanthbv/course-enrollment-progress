package com.example.lms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"userId","courseId","lessonId"}))
@Data
public class LessonCompletion {

    @Id
    @GeneratedValue
    private Long id;

    private Long userId;
    private Long courseId;
    private Long lessonId;

    private LocalDateTime completedAt = LocalDateTime.now();
}
