package org.prc.model;

import java.util.Objects;

public class Student {
    private int student_id;
    private String name;
    private String dept;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return student_id == student.student_id && Objects.equals(name, student.name) && Objects.equals(dept, student.dept);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student_id, name, dept);
    }

    public Student() {
    }

    public Student(int student_id, String name, String dept) {
        this.student_id = student_id;
        this.name = name;
        this.dept = dept;
    }

    public Student(String name, String dept) {
        this.name = name;
        this.dept = dept;
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }
}
