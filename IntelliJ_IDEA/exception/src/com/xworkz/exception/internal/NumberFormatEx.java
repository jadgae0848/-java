package com.xworkz.exception.internal;

public class NumberFormatEx {

    public static NumberFormatEx obj;

    public void numberFormat() throws Exception {
        throw new NumberFormatException("Cannot convert String to number");
    }
}
