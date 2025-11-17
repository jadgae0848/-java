package com.xworkz.exception.internal;

public class StateEx {

    public void stateException() throws Exception {
        throw new IllegalStateException("Object is in wrong state");
    }
}
