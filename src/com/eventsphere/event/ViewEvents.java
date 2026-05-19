package com.eventsphere.event;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.eventsphere.db.DBConnection;

public class ViewEvents {

    public static void viewAllEvents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM events";

            PreparedStatement pst = con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n===== EVENT LIST =====");

            while(rs.next()) {

                System.out.println("----------------------------");

                System.out.println("Event ID: " + rs.getInt("event_id"));
                System.out.println("Event Name: " + rs.getString("event_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Date: " + rs.getString("event_date"));
                System.out.println("Venue: " + rs.getString("venue"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Seats: " + rs.getInt("available_seats"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}