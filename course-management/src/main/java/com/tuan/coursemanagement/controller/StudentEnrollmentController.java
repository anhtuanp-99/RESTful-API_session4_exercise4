package com.tuan.coursemanagement.controller;

import com.tuan.coursemanagement.common.ApiResponse;
import com.tuan.coursemanagement.model.StudentEnrollment;
import com.tuan.coursemanagement.service.StudentEnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student-enrollments")
public class StudentEnrollmentController {

    private StudentEnrollmentService studentEnrollmentService;

    // Đăng kí một sinh viên vào khóa học
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enrollStudent(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {
      try {
          StudentEnrollment enrollment = studentEnrollmentService.enrollStudent(studentId, courseId);

          return ResponseEntity.status(HttpStatus.CREATED)
                  .body(ApiResponse.success("Đăng kí sinh viên vào khóa học thành công"));
      }  catch (IllegalArgumentException e) {
          return ResponseEntity.badRequest()
                  .body(ApiResponse.error(e.getMessage()));
      }
    }
}
