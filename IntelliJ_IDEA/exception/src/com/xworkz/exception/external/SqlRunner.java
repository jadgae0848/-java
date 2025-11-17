package com.xworkz.exception.external;

import com.xworkz.exception.internal.SqlEx;

public class SqlRunner {

    public static void main(String[] args) throws Exception {

        SqlEx ex = new SqlEx();
        ex.databaseError();

    }
}
