package com.student;
import java.util.*;
public class Main {
    static ArrayList<Student> students=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n1.Add Student\n2.View Students\n3.Search Student\n4.Exit");
            System.out.print("Enter choice: ");
            choice=sc.nextInt();
            switch(choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4:
                    System.out.println("Total Students: " + students.size());
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
                default: System.out.println("Invalid choice");
            }
        } while(choice!=5);
    }
    static void addStudent() {
        System.out.print("Enter ID: "); int id=sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: "); String name=sc.nextLine();
        System.out.print("Enter Department: "); String dept=sc.nextLine();
        System.out.print("Enter Marks: "); double marks=sc.nextDouble();
        students.add(new Student(id,name,dept,marks));
        System.out.println("Student added successfully");
    }
    static void viewStudents() {
        for(Student s:students){s.display(); System.out.println("----");}
    }
    static void searchStudent() {
        System.out.print("Enter Student ID: "); int id=sc.nextInt();
        for(Student s:students) if(s.getId()==id){s.display(); return;}
        System.out.println("Student not found");
    }
}
