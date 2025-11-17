package com.xworkz.exception.internal;

public class ClassEx {

    public void classNotFound() throws Exception {
        throw new ClassNotFoundException("Class not found");
    }
}
