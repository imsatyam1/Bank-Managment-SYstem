package main.util;

import java.sql.*;

public class DBConnection
{
    private static final String url = "";
    private static final String username = "";
    private static final String password = "";

    private DBConnection(){}

    public  static  Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url, username, password);
    }
}
