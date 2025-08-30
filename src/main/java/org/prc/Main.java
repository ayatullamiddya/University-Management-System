package org.prc;

import org.prc.exception.StudentCannotAddedException;
import org.prc.model.Student;
import org.prc.repository.IStudentRepository;
import org.prc.repository.StudentRepoImpl;
import org.prc.services.Istudentservice;
import org.prc.services.StudentServiceImpl;

import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Istudentservice studentservice = new StudentServiceImpl();
       System.out.println("Hello, welcome to Student Management System");
       Scanner scanner = null;
       int option = 5;
       while(option != 0) {
           System.out.println("Enter 1 for Add Student");
           System.out.println("Enter 2 for delete Student");
           System.out.println("Enter 3 for update Student");
           System.out.println("Enter 4 for find Student");
           System.out.println("Enter your option : ");
           scanner = new Scanner(System.in);
           option = scanner.nextInt();
           switch (option){
               case 1: {
                   System.out.println("Enter student first name: ");
                   String fname = scanner.next();
                   System.out.println("Enter student last name: ");
                   String lname = scanner.next();
                   System.out.println(fname+" "+lname);
                   System.out.println("Enter student dept: ");
                   String dept = scanner.next();
                   System.out.println(dept);
                   Student st = new Student(fname+" "+lname,dept);
                   int id = 0;
                   try {
                       id = studentservice.addStudent(st);
                   } catch (SQLException e) {
                       System.out.println(e.getMessage());
                   }
                   System.out.println("Student is added with id: "+id);
                   break;
               }
               case 2:{

                   break;
               }
               case 3:{

               }
               case 4:{

               }
           }



       }

    }
}