package com.tuan.coursemanagement.service;

import com.tuan.coursemanagement.model.Course;
import com.tuan.coursemanagement.model.Student;
import com.tuan.coursemanagement.model.StudentEnrollment;
import com.tuan.coursemanagement.repository.CourseRepository;
import com.tuan.coursemanagement.repository.StudentEnrollmentRepository;
import com.tuan.coursemanagement.repository.StudentRepository;
import jakarta.transaction.Transactional;

public class StudentEnrollmentService {
    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentEnrollmentService(StudentEnrollmentRepository studentEnrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // Đăng kí sinh viên vào khóa học
    @Transactional
    public StudentEnrollment enrollStudent(Long studenId, Long courseId) {
        Student student = studentRepository.findById(studenId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sinh viên với id: " + studenId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy khóa học với id: " + courseId));

        // Tạo bản ghi đăng kí
        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        return studentEnrollmentRepository.save(enrollment);
    }
}
