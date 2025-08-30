package org.prc.services;

import org.prc.exception.StudentCannotAddedException;
import org.prc.exception.StudnetNotFoundException;
import org.prc.model.Student;
import org.prc.repository.IStudentRepository;
import org.prc.repository.StudentRepoImpl;

import java.sql.SQLException;

public class StudentServiceImpl implements Istudentservice{
    IStudentRepository studentRepository = null;

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepoImpl();
    }

    @Override
    public int addStudent(Student s) throws StudentCannotAddedException, SQLException {
        int id = studentRepository.addStudent(s);
        return id;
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
    public Student searchStudent(int id) throws StudnetNotFoundException {
        return null;
    }
}
