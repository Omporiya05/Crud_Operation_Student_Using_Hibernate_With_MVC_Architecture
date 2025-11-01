package com.om;

import java.util.List;

//StudentDao dao1 = new StudentDaoImpl(); This line is correct but as per
// ethics it should have Loosely Coupling
// StudentDao dao = StudentDaoFactory.getStudentDao(); // <---- Example oF Loosely Coupling.

import java.util.Scanner;

import com.om.entities.Student;
import com.om.factory.StudentServiceFactory;
import com.om.service.StudentService;
import com.om.util.HibernateUtil;

public class App {
	public static void optionSave() {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter The Name oF Student : ");
		String name = sc.nextLine();

		System.out.print("Enter The Percentage oF Student : ");
		Double per = sc.nextDouble();

		System.out.print("Enter The City oF Student : ");
		String city = sc.next();

		Student s = new Student();
		s.setName(name);
		s.setPer(per);
		s.setCity(city);

		StudentService studentService = StudentServiceFactory.getStudentService();
		Integer status = studentService.addStudent(s);
		if (status != null) {
			System.out.println("Record Saved SuccesaFully With Roll Number :" + status);
		} else {
			System.out.println("Failed To Saved Record..!!!!");
		}
	}

	public static void optionFetchById() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Roll Number oF Student :");
		Integer rno = sc.nextInt();

		StudentService studentService = StudentServiceFactory.getStudentService();
		Student student = studentService.fetchStudentById(rno);

		if (student != null) {
			System.out.println("****** Record Found ******");
			System.out.println("--------------------------------------------");
			System.out.println("Student Roll Number : " + student.getRno());
			System.out.println("Student Name        : " + student.getName());
			System.out.println("Student Percentage  : " + student.getPer());
			System.out.println("Student City        : " + student.getCity());
		} else {
			System.out.println("No Record Foud  For Roll Number : " + rno);
		}

	}

	public static void optionFetchByName() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Name oF Student To Search :");
		String name = sc.nextLine();

		List<Student> list = StudentServiceFactory.getStudentService().fetchStudentByName(name);

		if (list != null && !list.isEmpty()) {
			System.out.println("****** Record Found ******");
			System.out.println("--------------------------------------------");

			for (Student student : list) {
				System.out.println("Student Roll Number : " + student.getRno());
				System.out.println("Student Name        : " + student.getName());
				System.out.println("Student Percentage  : " + student.getPer());
				System.out.println("Student City        : " + student.getCity());
			}
		} else {
			System.out.println("No Record Found  For Name : " + name);
		}
	}

	public static void optionFetchByCity() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The City oF Student To Search :");
		String city = sc.nextLine();

		List<Student> list = StudentServiceFactory.getStudentService().fetchStudentByCity(city);

		if (list != null && !list.isEmpty()) {
			System.out.println("****** Record Found ******");
			System.out.println("--------------------------------------------");

			for (Student student : list) {
				System.out.println("Student Roll Number : " + student.getRno());
				System.out.println("Student Name        : " + student.getName());
				System.out.println("Student Percentage  : " + student.getPer());
				System.out.println("Student City        : " + student.getCity());
			}
		} else {
			System.out.println("No Record Found  For City : " + city);
		}
	}

	public static void optionUpdate() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Roll Number oF Student :");
		Integer rno = sc.nextInt();

		StudentService studentService = StudentServiceFactory.getStudentService();
		boolean status = studentService.modifyStudent(rno);

		if (status) {
			System.out.println("Record is Updated SuccessFully For Roll Number : " + rno);
		} else {
			System.out.println("Unable To Updated Record For Roll Number : " + rno);
		}
	}

	public static void optionDelete() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter The Roll Number oF Student :");
		Integer rno = sc.nextInt();

		StudentService studentService = StudentServiceFactory.getStudentService();
		boolean status = studentService.removeStudent(rno);

		if (status) {
			System.out.println("Record is Deleted SuccessFully For Roll Number : " + rno);
		} else {
			System.out.println("Unable To Deleted Record For Roll Number : " + rno);
		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("\n MENU \n");
		while(true)
		{
			System.out.println("1. Save");
			System.out.println("2. FetchById");
			System.out.println("3. FetchByName");
			System.out.println("4. FetchByCity");
			System.out.println("5. Update");
			System.out.println("6. Delete");
			System.out.println("7. Exit");
			System.out.print("Enter Your Choice : ");
			int choice = sc.nextInt();
			
			switch(choice)
			{
				case 1:
						optionSave();
						break;
				case 2:
						optionFetchById();
						break;
				case 3:
						optionFetchByName();
						break;
				case 4:
						optionFetchByCity();
						break;
				case 5:
						optionUpdate();
						break;
				case 6:
						optionDelete();
						break;
				case 7:
						System.out.println("********* System ShutDown ***********");
						HibernateUtil.closeSessionFactory();
						System.exit(0);
			}
		}
	}
}
