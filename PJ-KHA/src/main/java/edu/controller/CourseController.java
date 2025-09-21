package edu.controller;

import edu.dto.CourseDTO;
import edu.service.CourseService;
import edu.util.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody CourseDTO dto) {
        CourseDTO created = courseService.create(dto);
        return ResponseEntity.status(201).body(ApiResponse.ok("Tạo khóa học thành công", created));
    }

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        List<CourseDTO> items = courseService.list(page, size);
        return ResponseEntity.ok(ApiResponse.ok("Lấy danh sách thành công", java.util.Map.of("items", items, "pagination", java.util.Map.of("currentPage", page, "pageSize", size, "totalItems", items.size()))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        var dto = courseService.getById(id);
        return ResponseEntity.ok(ApiResponse.ok("Lấy chi tiết thành công", dto));
    }
}

