package com.Student_Management_System.serviceimp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Student_Management_System.entity.Student;
import com.Student_Management_System.repository.Repositorys;
import com.Student_Management_System.service.Services;

@Service
public class ServiceImp implements Services{

	@Autowired
	Repositorys rs;
	@Override
	public List<Student> getallstud() {
		// TODO Auto-generated method stub
		List<Student>list=rs.findAll();
		return list;
	}
	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return rs.save(student);
	}
	@Override
	public Student getById(int id) {
		// TODO Auto-generated method stub
		return rs.findById(id).get();
	}
	@Override
	public void deleteById(int id) {
		
		rs.deleteById(id);
		
	}
	

}
