package com.om.service;

import java.util.List;

import com.om.entities.Student;

public interface StudentService 
{
	public abstract Integer addStudent(Student student);
	public abstract Student fetchStudentById(Integer id);
	public abstract List<Student> fetchStudentByName(String name);
	public abstract List<Student> fetchStudentByCity(String city);
	public abstract boolean modifyStudent(Integer id);
	public abstract boolean removeStudent(Integer id);
}
