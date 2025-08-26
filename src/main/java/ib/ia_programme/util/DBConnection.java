package ib.ia_programme.util;

import java.sql.*;


public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/daily_log";  //valszeg más url-ed lesz
    private static final String USER = "root";  //ez nem tudom, hogy változik-e
    private static final String PASSWORD = "23429272Ada_"; //ide kell a megadott jelszavad

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
