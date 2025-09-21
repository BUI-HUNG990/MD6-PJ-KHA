package edu.service.impl;

import edu.dto.CourseDTO;
import edu.entity.Course;
import edu.entity.User;
import edu.mapper.MapperUtil;
import edu.repository.CourseRepository;
import edu.repository.UserRepository;
import edu.service.CourseService;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public CourseServiceImpl(CourseRepository courseRepository, UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CourseDTO create(CourseDTO dto) {
        Course c = new Course();
        c.setTitle(dto.title());
        c.setDescription(dto.description());
        if (dto.teacherId() != null) {
            User t = userRepository.findById(dto.teacherId()).orElseThrow();
            c.setTeacher(t);
        }
        Course saved = courseRepository.save(c);
        return MapperUtil.toCourseDTO(saved);
    }

    @Override
    public List<CourseDTO> list(int page, int size) {
        return courseRepository.findAll(PageRequest.of(page, size)).stream().map(MapperUtil::toCourseDTO).collect(Collectors.toList());
    }

    @Override
    public CourseDTO getById(Long id) {
        return courseRepository.findById(id).map(MapperUtil::toCourseDTO).orElseThrow();
    }
}

