package com.tuan.coursemanagement.repository;

import com.tuan.coursemanagement.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InstructorRepository extends JpaRepository<Instructor, Long> {


}
