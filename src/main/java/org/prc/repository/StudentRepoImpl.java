package org.prc.repository;

import org.prc.exception.StudentCannotAddedException;
import org.prc.exception.StudnetNotFoundException;
import org.prc.model.Student;

import java.sql.*;

public class StudentRepoImpl implements IStudentRepository{
    String jdbcUrl = null;
    String username =  null;  // 👈 change this to your MySQL username
    String password = null;
    Connection connection = null;
    Statement statement = null;
    ResultSet resultSet = null;
    public StudentRepoImpl() {
        this.jdbcUrl = "jdbc:mysql://localhost:3306/stdb?useSSL=false&serverTimezone=UTC";
        this. username = "root";      // 👈 change this to your MySQL username
        this. password = "1234";
       try {
           Class.forName("com.mysql.cj.jdbc.Driver");

           // Create connection
           this.connection = DriverManager.getConnection(jdbcUrl, username, password);
           System.out.println("✅ Connected to MySQL!");
           this.statement = connection.createStatement();
           //this.resultSet = statement.executeQuery("select * from student");

           // Print results
           /*while (resultSet.next()) {
               System.out.println(resultSet.getInt("student_id"));
           }*/
       }catch (Exception e){
           System.out.println(e.getMessage());
       }
    }

    @Override
    public int addStudent(Student s) throws StudentCannotAddedException, SQLException {
        String sqlQuery = "INSERT INTO student (name, dept) VALUES (?, ?)";
        PreparedStatement ps = connection.prepareStatement(sqlQuery);
        ps.setString(1, s.getName());
        ps.setString(2, s.getDept());


        int i = ps.executeUpdate();
        if(i == 0)
            throw new StudentCannotAddedException("Student doesn't added to database");
        return 0;
    }

    @Override
    public int deleteStudent(int id) throws StudnetNotFoundException {
        return 0;
    }

    @Override
    public int updateStudent(Student student) throws StudnetNotFoundException {
        return 0;
    }

    @Override
    public Student searchStudent(int id) throws StudnetNotFoundException, SQLException {
       String sqlQuery = "select * from student where student_id = ?";
        PreparedStatement ps = connection.prepareStatement(sqlQuery);
        ps.setString(1, String.valueOf(id));

        resultSet = statement.executeQuery(sqlQuery);
       Student st = null;

           while (resultSet.next()) {
                st = new Student(resultSet.getInt("student_id"),resultSet.getString("name"),resultSet.getString("dept"));
               System.out.println(resultSet.getInt("student_id"));


           }
        return st;
    }
}
