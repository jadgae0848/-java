package com.xworkz.exception.internal;

import java.io.FileNotFoundException;

public class FileEx {

    public void fileException() throws Exception {
        throw new FileNotFoundException("File not found");
    }
}
