package com.example.lms.controller;

import com.example.lms.dto.EnrollmentRequestDTO;
import com.example.lms.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/courses/{courseId}/enroll")
    public ResponseEntity<String> enrollUser(
            @PathVariable Long courseId,
            @RequestBody EnrollmentRequestDTO dto) {

        return ResponseEntity.ok(enrollmentService.enroll(dto.getUserId(), courseId));
    }
}
