package com.xworkz.exception.internal;

import java.sql.SQLException;

public class SqlEx {

    public void databaseError() throws Exception {
        throw new SQLException("Database connection failed");
    }
}
