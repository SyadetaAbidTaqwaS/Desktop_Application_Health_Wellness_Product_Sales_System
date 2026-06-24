package com.gstock.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection(String target) {
        try {
            String url = "jdbc:mysql://localhost:3306/toko_gym"; // ganti sesuai FlyEnv
            String user = target;
            String pass = "";
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}
