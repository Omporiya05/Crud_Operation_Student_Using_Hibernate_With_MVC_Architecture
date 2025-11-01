package com.om.factory;

import com.om.service.StudentService;
import com.om.service.StudentServiceImpl;

public class StudentServiceFactory 
{
	private static StudentService studentService = null;
	private StudentServiceFactory()
	{	
	}
	
	public static StudentService getStudentService() 
	{
		if(studentService == null)
		{
			studentService = new StudentServiceImpl();
		}
		return studentService;
	}
}
