package com.Student_Management_System.service;

import java.util.List;

import com.Student_Management_System.entity.Student;

public interface Services{

	public List<Student> getallstud();
	public Student saveStudent(Student student);
	public Student getById(int id);
	public void deleteById(int id);
}
