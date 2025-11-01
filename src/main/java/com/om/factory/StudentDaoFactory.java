package com.om.factory;

import com.om.dao.StudentDao;
import com.om.dao.StudentDaoImpl;

public class StudentDaoFactory 
{
	private static StudentDao studentDao = null;
	
	private StudentDaoFactory() {
		
	}
	
	public static StudentDao getStudentDao()
	{
		if(studentDao == null)
		{
			studentDao = new StudentDaoImpl();
		}
		return studentDao;
	}
}
