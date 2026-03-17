package com.klef.fsad.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.fsad.entity.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

}