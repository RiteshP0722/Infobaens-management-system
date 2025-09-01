//package com.util;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class DBConnection {
//
//	
//	private static Connection con;
//
//    private DBConnection() {}
//
//    public static Connection getConnection() {
//        try {   if (con == null || con.isClosed()) {
//        
//                Class.forName("com.mysql.cj.jdbc.Driver");
//                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/infobeans_test", "root", "root");
//            } 
//        }
//        catch (ClassNotFoundException | SQLException e) {
//                e.printStackTrace();
//            }
//        
//        return con;
//    }
//}



package com.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static Connection con;

    private DBConnection() {}

    public static synchronized Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Properties props = loadProps();
                String url  = props.getProperty("db.url");
                String user = props.getProperty("db.user");
                String pass = props.getProperty("db.password");
                con = DriverManager.getConnection(url, user, pass);
                System.out.println("✅ Database Connected Successfully!");
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("❌ Database Connection Failed!");
            e.printStackTrace();
        }
        return con;
    }

    public static void closeConnection() {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("🔒 Database Connection Closed!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static Properties loadProps() {
        Properties p = new Properties();
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) throw new RuntimeException("db.properties not found on classpath");
            p.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load db.properties", e);
        }
        return p;
    }
}


