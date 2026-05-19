package com.eventsphere.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class ForgotPassword {

    public static void resetPassword() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== FORGOT PASSWORD =====");

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Registered Email: ");
            String email = sc.nextLine();

            // Check user exists
            String checkQuery =
                    "SELECT * FROM users WHERE username=? AND email=?";

            PreparedStatement pst1 =
                    con.prepareStatement(checkQuery);

            pst1.setString(1, username);
            pst1.setString(2, email);

            ResultSet rs = pst1.executeQuery();

            if(rs.next()) {

                System.out.print("Enter New Password: ");
                String newPassword = sc.nextLine();

                String updateQuery =
                        "UPDATE users SET password=? WHERE username=?";

                PreparedStatement pst2 =
                        con.prepareStatement(updateQuery);

                pst2.setString(1, newPassword);
                pst2.setString(2, username);

                int rows = pst2.executeUpdate();

                if(rows > 0) {

                    System.out.println("Password Reset Successful");

                } else {

                    System.out.println("Password Reset Failed");
                }

            } else {

                System.out.println("Invalid Username or Email");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}