package edu.upc.dsa.db.orm;

import edu.upc.dsa.db.DBUtils;
import java.sql.Connection;
import java.sql.DriverManager;

public class FactorySession {

    public static Session openSession() {
        Connection conn = getConnection();
        return new SessionImpl(conn);
    }

    public static Connection getConnection() {
        try {
            return DBUtils.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Session openSession(String url, String user, String password) {
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            return new SessionImpl(conn);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}