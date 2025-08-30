package org.prc.exception;

public class StudentCannotAddedException extends RuntimeException{

    public StudentCannotAddedException(String msg){
        super(msg);
    }
}
