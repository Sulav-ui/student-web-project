package com.shiva.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shiva.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
