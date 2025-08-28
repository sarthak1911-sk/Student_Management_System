package com.Student_Management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Student_Management_System.entity.Student;

@Repository
public interface Repositorys  extends JpaRepository<Student, Integer>{

}
