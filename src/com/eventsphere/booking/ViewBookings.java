package com.eventsphere.booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.eventsphere.db.DBConnection;

public class ViewBookings {

    public static void viewBookings() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM bookings";

            PreparedStatement pst = con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n===== BOOKING HISTORY =====");

            while(rs.next()) {

                System.out.println("--------------------------");

                System.out.println("Booking ID: " + rs.getInt("booking_id"));
                System.out.println("User ID: " + rs.getInt("user_id"));
                System.out.println("Event ID: " + rs.getInt("event_id"));
                System.out.println("Tickets: " + rs.getInt("tickets"));
                System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                System.out.println("Booking Date: " + rs.getString("booking_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}