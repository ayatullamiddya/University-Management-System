package org.prc.repository;

import org.prc.exception.StudentCannotAddedException;
import org.prc.exception.StudnetNotFoundException;
import org.prc.model.Student;

import java.sql.SQLException;
public interface IStudentRepository {
    int  addStudent(Student s ) throws StudentCannotAddedException, SQLException;
    int  deleteStudent(int id)throws StudnetNotFoundException;
    int updateStudent(Student student)throws StudnetNotFoundException ;
    Student searchStudent(int id) throws StudnetNotFoundException, SQLException;
}
