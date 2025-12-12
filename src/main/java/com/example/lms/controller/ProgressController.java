package com.example.lms.controller;

import com.example.lms.dto.LessonCompletionDTO;
import com.example.lms.dto.ProgressResponseDTO;
import com.example.lms.service.ProgressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ProgressController {

    private final ProgressService progressService;

    @PostMapping("/courses/{courseId}/lessons/{lessonId}/complete")
    public ResponseEntity<String> completeLesson(
            @PathVariable Long courseId,
            @PathVariable Long lessonId,
            @RequestBody LessonCompletionDTO dto) {

        return ResponseEntity.ok(progressService.completeLesson(dto.getUserId(), courseId, lessonId));
    }

    @GetMapping("/users/{userId}/courses/{courseId}/progress")
    public ResponseEntity<ProgressResponseDTO> getProgress(
            @PathVariable Long userId,
            @PathVariable Long courseId) {

        Map<String, Object> progress = progressService.getProgress(userId, courseId);

        ProgressResponseDTO dto = new ProgressResponseDTO();
        dto.setUserId(userId);
        dto.setCourseId(courseId);
        dto.setTotalLessons(((Number)progress.get("totalLessons")).longValue());
        dto.setCompletedLessons(((Number)progress.get("completedLessons")).longValue());
        dto.setProgressPercent(((Number)progress.get("progressPercent")).doubleValue());

        return ResponseEntity.ok(dto);
    }
}
