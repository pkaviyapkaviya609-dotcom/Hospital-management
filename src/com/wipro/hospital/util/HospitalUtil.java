package com.wipro.hospital.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class HospitalUtil {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe",
                    "system",
                    "system123"
                );
            
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
