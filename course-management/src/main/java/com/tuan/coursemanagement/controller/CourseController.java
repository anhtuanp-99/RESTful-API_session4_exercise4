package com.tuan.coursemanagement.controller;

import com.tuan.coursemanagement.common.ApiResponse;
import com.tuan.coursemanagement.dto.CourseCreateRequest;
import com.tuan.coursemanagement.dto.CourseUpdateRequest;
import com.tuan.coursemanagement.model.Course;
import com.tuan.coursemanagement.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> getAll(@RequestBody CourseCreateRequest request) {
        Course created = courseService.createCourse(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(created, "Tạo khóa học thành công"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request) {
        try {
            Course updated = courseService.updateCourse(id, request);
            return ResponseEntity.ok(
                    ApiResponse.success(updated, "Cập nhật khóa học thành công")
            );
        } catch (IllegalArgumentException e) {
            // Kiểm tra nếu là lỗi không tìm thấy → 404, còn lỗi khác → 400
            if (e.getMessage().contains("Không tìm thấy")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error(e.getMessage()));
            }
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}
