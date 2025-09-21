package edu.service;

import edu.dto.LessonDTO;

import java.util.List;

public interface LessonService {
    LessonDTO create(LessonDTO dto);

    List<LessonDTO> listByCourse(Long courseId);
}

