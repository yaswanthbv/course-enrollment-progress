package com.example.lms.service;

import com.example.lms.entity.Course;
import com.example.lms.entity.LessonCompletion;
import com.example.lms.repository.CourseRepository;
import com.example.lms.repository.LessonCompletionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProgressService {

    private final LessonCompletionRepository lessonRepo;
    private final CourseRepository courseRepo;

    public String completeLesson(Long userId, Long courseId, Long lessonId) {

        if (lessonRepo.existsByUserIdAndCourseIdAndLessonId(userId, courseId, lessonId)) {
            return "Lesson already completed";
        }

        LessonCompletion lc = new LessonCompletion();
        lc.setUserId(userId);
        lc.setCourseId(courseId);
        lc.setLessonId(lessonId);

        lessonRepo.save(lc);
        return "Lesson completed";
    }

    public Map<String, Object> getProgress(Long userId, Long courseId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        long completed = lessonRepo.countByUserIdAndCourseId(userId, courseId);

        Map<String, Object> response = new HashMap<>();
        response.put("totalLessons", course.getTotalLessons());
        response.put("completedLessons", completed);
        double percent = course.getTotalLessons() == 0 ? 0.0 : (completed * 100.0) / course.getTotalLessons();
        response.put("progressPercent", percent);

        return response;
    }
}
