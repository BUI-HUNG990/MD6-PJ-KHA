package edu.service;

import edu.dto.CourseDTO;

import java.util.List;

public interface CourseService {
    CourseDTO create(CourseDTO dto);

    List<CourseDTO> list(int page, int size);

    CourseDTO getById(Long id);
}

