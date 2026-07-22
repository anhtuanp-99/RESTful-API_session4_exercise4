package com.tuan.coursemanagement.service;

import com.tuan.coursemanagement.dto.CourseCreateRequest;
import com.tuan.coursemanagement.dto.CourseUpdateRequest;
import com.tuan.coursemanagement.model.Course;
import com.tuan.coursemanagement.model.Instructor;
import com.tuan.coursemanagement.repository.CourseRepository;
import com.tuan.coursemanagement.repository.InstructorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    // Lấy danh sách tất cả khóa học
    public List<Course> findAllCousrse() {
        return courseRepository.findAll();
    }

    // Lấy khóa học theo ID
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy khóa học nào với id " + id));
    }

    // Lấy khóa học theo instructor_id
    public List<Course> getCourseByInstructorId(Long instructorId) {
        return courseRepository.findById(instructorId)
                .stream()
                .filter(c -> c.getInstructor().getId().equals(instructorId))
                .toList();
    }

    // Tạo mới khóa học
    @Transactional
    public Course createCourse(CourseCreateRequest request) {
        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy giảng viên với id " + request.getInstructorId()));

        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }

    // Cập nhật khóa học theo ID
    @Transactional
    public Course updateCourse(Long id, CourseUpdateRequest request) {
        Course existing = getCourseById(id);

        if (request.getInstructorId() != null && !request.getInstructorId().equals(existing.getInstructor().getId())) {
            Instructor instructor = instructorRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy giảng viên với id " + request.getInstructorId()));
            existing.setInstructor(instructor);
        }

        if (request.getTitle() != null) {
            existing.setTitle(request.getTitle());
        }
        if (request.getStatus() != null) {
            existing.setStatus(request.getStatus());
        }
        return courseRepository.save(existing);
    }
}
