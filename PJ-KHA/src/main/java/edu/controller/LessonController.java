package edu.controller;

import edu.dto.LessonDTO;
import edu.service.LessonService;
import edu.util.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {
    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @PreAuthorize("hasRole('TEACHER')")
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody LessonDTO dto) {
        var created = lessonService.create(dto);
        return ResponseEntity.status(201).body(ApiResponse.ok("Tạo bài học thành công", created));
    }

    @GetMapping("/by-course/{courseId}")
    public ResponseEntity<?> listByCourse(@PathVariable Long courseId) {
        List<LessonDTO> list = lessonService.listByCourse(courseId);
        return ResponseEntity.ok(ApiResponse.ok("Lấy danh sách bài học", list));
    }
}
