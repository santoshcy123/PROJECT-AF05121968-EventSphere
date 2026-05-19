package com.eventsphere.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import com.eventsphere.user.UserMenu;

import com.eventsphere.db.DBConnection;

public class UserLogin {

    public static void loginUser() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== USER LOGIN =====");

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            // Validation
            if(username.isEmpty() || password.isEmpty()) {
                System.out.println("Username or Password cannot be empty");
                return;
            }

            String query = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if(rs.next()) {

            	System.out.println("Login Successful");
            	System.out.println("Welcome " + rs.getString("full_name"));

            	UserMenu.userPanel();

            } else {

                System.out.println("Invalid Username or Password");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}