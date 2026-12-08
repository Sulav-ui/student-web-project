package com.shiva.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiva.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

}
