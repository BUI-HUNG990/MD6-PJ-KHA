package edu.mapper;

import edu.dto.CourseDTO;
import edu.dto.UserDTO;
import edu.entity.Course;
import edu.entity.User;

import java.util.stream.Collectors;

public class MapperUtil {
    public static UserDTO toUserDTO(User u) {
        return new UserDTO(u.getId(), u.getUsername(), u.getEmail(), u.getRoles().stream().map(Enum::name).collect(Collectors.toSet()));
    }

    public static CourseDTO toCourseDTO(Course c) {
        return new CourseDTO(c.getId(), c.getTitle(), c.getDescription(), c.getTeacher() == null ? null : c.getTeacher().getId());
    }
}

