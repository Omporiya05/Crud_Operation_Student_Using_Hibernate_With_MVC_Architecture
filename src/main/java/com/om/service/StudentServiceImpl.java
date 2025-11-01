package com.om.service;

import java.util.List;
import java.util.Scanner;

import com.om.dao.StudentDao;
import com.om.entities.Student;
import com.om.factory.StudentDaoFactory;

public class StudentServiceImpl implements StudentService
{

	@Override
	public Integer addStudent(Student student) 
	{
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
		
		student.setName(student.getName().toLowerCase());
		student.setCity(student.getCity().toLowerCase());
		
		return studentDao.saveStudent(student);
	}

	@Override
	public Student fetchStudentById(Integer id) {
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
		return studentDao.findStudentById(id);
	}

	@Override
	public List<Student> fetchStudentByName(String name) {
		return StudentDaoFactory.getStudentDao().findStudentByName(name.toLowerCase());
	}

	@Override
	public List<Student> fetchStudentByCity(String city) {
		// TODO Auto-generated method stub
		return  StudentDaoFactory.getStudentDao().findStudentByCity(city.toLowerCase());
	}

	@Override
	public boolean modifyStudent(Integer id) {
		StudentDao studentDao =  StudentDaoFactory.getStudentDao();
		Student student = studentDao.findStudentById(id);
		
		if(student != null)
		{
			Scanner sc = new Scanner(System.in);
			System.out.print("[Old Name :" + student.getName() + "] Enter New Name : ");
			student.setName(sc.nextLine());
			
			System.out.print("[Old Percentage : " + student.getPer() + "] Enter New Percentage : ");
			student.setPer(sc.nextDouble());
			
			System.out.print("[Old City     : " + student.getCity() + "] Enter New City : ");
			student.setCity(sc.next());
			
			return studentDao.updateStudent(student);
		}
		else {
			
			
			return false;
		}
			
	}

	@Override
	public boolean removeStudent(Integer id) {
		StudentDao studentDao = StudentDaoFactory.getStudentDao();
		Student student = studentDao.findStudentById(id);
		
		if(student == null)
		{
			return false;
		}
		else {
			return studentDao.deleteStudent(student);
		}
		
	}
	
}