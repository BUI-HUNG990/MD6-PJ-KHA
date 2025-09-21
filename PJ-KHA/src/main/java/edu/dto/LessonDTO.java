package edu.dto;

public record LessonDTO(Long id, String title, String content, String scheduledAt, Long courseId) {
}

