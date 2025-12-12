package com.example.lms.dto;

import lombok.Data;

@Data
public class ProgressResponseDTO {
    private Long courseId;
    private Long userId;
    private long totalLessons;
    private long completedLessons;
    private double progressPercent;
}
