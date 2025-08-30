package org.prc.services;

import org.prc.exception.StudentCannotAddedException;
import org.prc.exception.StudnetNotFoundException;
import org.prc.model.Student;

import java.sql.SQLException;

public interface Istudentservice {
    int  addStudent(Student s ) throws StudentCannotAddedException, SQLException;
    int  deleteStudent(int id)throws StudnetNotFoundException;
    int updateStudent(Student student)throws StudnetNotFoundException ;
    Student searchStudent(int id)throws StudnetNotFoundException;
}
