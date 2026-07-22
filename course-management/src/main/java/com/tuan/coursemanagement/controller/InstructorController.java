package com.tuan.coursemanagement.controller;

import com.tuan.coursemanagement.common.ApiResponse;
import com.tuan.coursemanagement.dto.InstructorCreateRequest;
import com.tuan.coursemanagement.model.Instructor;
import com.tuan.coursemanagement.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(
            @RequestBody InstructorCreateRequest request) {
        Instructor created = instructorService.createInstructor(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(created, "Tạo giảng viên thành công"));
    }
}
