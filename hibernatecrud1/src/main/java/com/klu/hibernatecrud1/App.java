package com.klu.hibernatecrud1;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= STUDENT CRUD MENU =========");
            System.out.println("1. Add Student");
            System.out.println("2. View Student by ID");
            System.out.println("3. View All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Count The Number Of Students");
            System.out.println("7. Get The Detail By Name");
            System.out.println("8. Exit");
            System.out.println("====================================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {

                case 1: 
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter City: ");
                    String city = sc.nextLine();

                    Student s = new Student(name, city);
                    dao.saveStudent(s);

                    System.out.println("Student added successfully. ID = " + s.getId());
                    break;

                case 2: 
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    Student st = dao.getStudent(id);
                    if (st != null) {
                        System.out.println("ID: " + st.getId());
                        System.out.println("Name: " + st.getName());
                        System.out.println("City: " + st.getCity());
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3: 
                    List<Student> list = dao.getAllStudents();
                    if (list.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("\nID\tNAME\tCITY");
                        System.out.println("-----------------------");
                        for (Student stu : list) {
                            System.out.println(stu);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    Student us = dao.getStudent(uid);
                    if (us != null) {
                        System.out.print("Enter New City: ");
                        String newCity = sc.nextLine();

                        us.setCity(newCity);
                        dao.updateStudent(us);

                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5: 
                    System.out.print("Enter Student ID to Delete: ");
                    int did = sc.nextInt();

                    boolean deleted = dao.deleteStudent(did);
                    if (deleted) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;
                case 6:
                	System.out.println("Total Students: " + dao.countStudent());
                	break;
                case 7:
                	System.out.println("Enter a Name of Student");
                	String nameS = sc.nextLine();
                	List<Student> s2 = dao.detailsByName(nameS);
                	for(Student s1: s2)
                	{
                		System.out.println(s1);
                	}
                	break;
                case 8:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
        HibernateUtil.getFactory().close();
    }
}
