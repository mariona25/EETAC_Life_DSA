package edu.upc.dsa.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtils {
    public static final String DB_NAME = "eetac_life_db";
    public static final String DB_HOST = "127.0.0.1";
    public static final String DB_USER = "root";
    public static final String DB_PASS = "mariadbeetac26";
    public static final String DB_PORT = "3306";

    public static String getDb() { return DB_NAME; }
    public static String getDbHost() { return DB_HOST; }
    public static String getDbUser() { return DB_USER; }
    public static String getDbPasswd() { return DB_PASS; }
    public static String getDbPort() { return DB_PORT; }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                "jdbc:mariadb://" + getDbHost() + ":" + getDbPort() + "/" + getDb()
                        + "?user=" + getDbUser() + "&password=" + getDbPasswd()
        );
    }
}