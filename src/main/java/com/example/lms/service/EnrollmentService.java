package com.example.lms.service;

import com.example.lms.entity.Enrollment;
import com.example.lms.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public String enroll(Long userId, Long courseId) {
        if (enrollmentRepository.existsByUserIdAndCourseId(userId, courseId)) {
            return "User already enrolled";
        }

        Enrollment e = new Enrollment();
        e.setUserId(userId);
        e.setCourseId(courseId);

        enrollmentRepository.save(e);
        return "Enrollment successful";
    }
}
