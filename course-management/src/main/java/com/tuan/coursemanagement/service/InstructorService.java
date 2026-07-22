package com.tuan.coursemanagement.service;

import com.tuan.coursemanagement.dto.InstructorCreateRequest;
import com.tuan.coursemanagement.model.Instructor;
import com.tuan.coursemanagement.repository.InstructorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    // Lấy tất cả giảng viên
    public List<Instructor> findAllInstructor() {
        return instructorRepository.findAll();
    }

    // Tìm giảng viên theo ID
    public Instructor findInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy thông tin giảng viên với id " + id));
    }

    // Tạo giảng viên
    @Transactional
    public Instructor createInstructor(InstructorCreateRequest request) {
        Instructor instructor = new Instructor();
        instructor.setName(request.getName());
        instructor.setEmail(request.getEmail());

        return instructorRepository.save(instructor);
    }

    // Cập nhật giảng viên theo ID
    @Transactional
    public Instructor updateInstructor(Long id, InstructorCreateRequest request) {
        Instructor existing = findInstructorById(id);
        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        return instructorRepository.save(existing);
    }

    // Xóa giảng viên theo ID
    public void deleteInstructor(Long id) {
        Instructor instructor = findInstructorById(id);
        instructorRepository.delete(instructor);
    }
}
