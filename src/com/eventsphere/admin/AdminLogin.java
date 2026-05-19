package com.eventsphere.admin;

import com.eventsphere.admin.AdminMenu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class AdminLogin {

    public static void loginAdmin() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== ADMIN LOGIN =====");

            System.out.print("Enter Admin Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Admin Password: ");
            String password = sc.nextLine();

            // Validation
            if(username.isEmpty() || password.isEmpty()) {

                System.out.println("Fields Cannot Be Empty");
                return;
            }

            String query = "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if(rs.next()) {

            	System.out.println("Admin Login Successful");
            	System.out.println("Welcome Admin");

            	AdminMenu.adminPanel();

            } else {

                System.out.println("Invalid Admin Credentials");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}