package com.xworkz.exception.internal;

import java.io.IOException;

public class IoEx {

    public void ioException() throws Exception {
        throw new IOException("Problem reading data");
    }
}
