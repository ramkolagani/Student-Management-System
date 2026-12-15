package com.sms;
import java.util.ArrayList;

public class StudentService {
   
	
	 private ArrayList<Student> students = new ArrayList<>();
	 private StudentDAO dao = new StudentDAO();

	    // Add student


public void addStudent(Student student) {

    boolean result = dao.addStudent(student);

    if (result) {
        System.out.println("Student added successfully!");
    } else {
        System.out.println("Failed to add student!");
    }
}



	    // Display all students

public void viewStudents() {
    dao.viewAllStudents();
}


	    


public void searchStudent(int id) {
    dao.searchStudent(id);
}


public void deleteStudent(int id) {
    dao.deleteStudent(id);
}



public void updateStudent(int id, String name, int age) {
    dao.updateStudent(id, name, age);
}






}

