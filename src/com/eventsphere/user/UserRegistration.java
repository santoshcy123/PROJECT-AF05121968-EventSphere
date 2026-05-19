package com.eventsphere.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class UserRegistration {

    public static void registerUser() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== User Registration =====");

            System.out.print("Enter Full Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            // Validation
            if(name.isEmpty() || email.isEmpty() || phone.isEmpty()
                    || username.isEmpty() || password.isEmpty()) {

                System.out.println("Fields cannot be empty");
                return;
            }

            String query = "INSERT INTO users(full_name,email,phone,username,password) VALUES(?,?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, phone);
            pst.setString(4, username);
            pst.setString(5, password);

            int rows = pst.executeUpdate();

            if(rows > 0) {
                System.out.println("User Registered Successfully");
            }
            else {
                System.out.println("Registration Failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}