package edu.service.impl;

import edu.dto.LessonDTO;
import edu.entity.Course;
import edu.entity.Lesson;
import edu.repository.CourseRepository;
import edu.repository.LessonRepository;
import edu.service.LessonService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    public LessonServiceImpl(LessonRepository lessonRepository, CourseRepository courseRepository) {
        this.lessonRepository = lessonRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public LessonDTO create(LessonDTO dto) {
        Lesson l = new Lesson();
        l.setTitle(dto.title());
        l.setContent(dto.content());
        if (dto.scheduledAt() != null && !dto.scheduledAt().isBlank()) {
            l.setScheduledAt(LocalDateTime.parse(dto.scheduledAt()));
        }
        if (dto.courseId() != null) {
            Course c = courseRepository.findById(dto.courseId()).orElseThrow();
            l.setCourse(c);
        }
        Lesson saved = lessonRepository.save(l);
        return new LessonDTO(saved.getId(), saved.getTitle(), saved.getContent(), saved.getScheduledAt() == null ? null : saved.getScheduledAt().toString(), saved.getCourse() == null ? null : saved.getCourse().getId());
    }

    @Override
    public List<LessonDTO> listByCourse(Long courseId) {
        Course c = courseRepository.findById(courseId).orElseThrow();
        return c.getLessons() == null ? java.util.List.of() : c.getLessons().stream().map(l -> new LessonDTO(l.getId(), l.getTitle(), l.getContent(), l.getScheduledAt() == null ? null : l.getScheduledAt().toString(), courseId)).collect(Collectors.toList());
    }
}

