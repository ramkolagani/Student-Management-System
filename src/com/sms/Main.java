
package com.sms;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
           

            System.out.print("Enter your choice: ");
            int choice;

            try {
                choice = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                sc.nextLine();
                continue;
            }

            switch (choice) {


case 1:

    int id;

    while (true) {
        System.out.print("Enter Student ID: ");

        try {
            id = sc.nextInt();

            if (id <= 0) {
                System.out.println("Student ID must be positive!");
                continue;
            }

            break;

        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a valid numeric ID!");
            sc.nextLine();
        }
    }

    sc.nextLine();

    String name;

    while (true) {
        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Student name cannot be empty!");
            continue;
        }

        if (!name.matches("[a-zA-Z ]+")) {
            System.out.println("Student name must contain only letters!");
            continue;
        }

        break;
    }

    int age;

    while (true) {
        System.out.print("Enter Student Age: ");

        try {
            age = sc.nextInt();

            if (age <= 0 || age > 100) {
                System.out.println("Age must be between 1 and 100!");
                continue;
            }

            break;

        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a valid age!");
            sc.nextLine();
        }
    }

    Student student = new Student(id, name, age);
    service.addStudent(student);

    break;


                case 2:

                    service.viewStudents();
                    break;

                
                case 3:
                    int searchId;

                    while (true) {
                        System.out.print("Enter Student ID to Search: ");

                        try {
                            searchId = sc.nextInt();

                            if (searchId <= 0) {
                                System.out.println("Student ID must be positive!");
                                continue;
                            }

                            break;

                        } catch (java.util.InputMismatchException e) {
                            System.out.println("Please enter a valid numeric ID!");
                            sc.nextLine();
                        }
                    }

                    service.searchStudent(searchId);
                    break;
                   
                case 4:




    int updateId;

    while (true) {
        System.out.print("Enter Student ID to Update: ");

        try {
            updateId = sc.nextInt();

            if (updateId <= 0) {
                System.out.println("Student ID must be positive!");
                continue;
            }

            break;

        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a valid numeric ID!");
            sc.nextLine();
        }
    }

    sc.nextLine();

    String newName;

    while (true) {
        System.out.print("Enter New Student Name: ");
        newName = sc.nextLine();

        if (newName.trim().isEmpty()) {
            System.out.println("Student name cannot be empty!");
            continue;
        }

        if (!newName.matches("[a-zA-Z ]+")) {
            System.out.println("Student name must contain only letters!");
            continue;
        }

        break;
    }
    int newAge;

    while (true) {
        System.out.print("Enter New Age: ");

        try {
            newAge = sc.nextInt();

            if (newAge <= 0 || newAge > 100) {
                System.out.println("Age must be between 1 and 100!");
                continue;
            }

            break;

        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a valid age!");
            sc.nextLine();
        }
    }

    service.updateStudent(updateId, newName, newAge);

    break;



case 5:

    int deleteId;

    while (true) {
        System.out.print("Enter Student ID to Delete: ");

        try {
            deleteId = sc.nextInt();

            if (deleteId <= 0) {
                System.out.println("Student ID must be positive!");
                continue;
            }

            break;

        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a valid numeric ID!");
            sc.nextLine();
        }
    }

    service.deleteStudent(deleteId);

    break;



                case 6:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}

