package com.eventsphere.event;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class SearchEvent {

    public static void searchEvent() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== SEARCH EVENT =====");

            System.out.print("Enter Event Name or Category: ");

            String keyword = sc.nextLine();

            String query =
                    "SELECT * FROM events WHERE event_name LIKE ? OR category LIKE ?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, "%" + keyword + "%");
            pst.setString(2, "%" + keyword + "%");

            ResultSet rs = pst.executeQuery();

            boolean found = false;

            while(rs.next()) {

                found = true;

                System.out.println("----------------------------");

                System.out.println("Event ID: " + rs.getInt("event_id"));
                System.out.println("Event Name: " + rs.getString("event_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Date: " + rs.getString("event_date"));
                System.out.println("Venue: " + rs.getString("venue"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Seats: " + rs.getInt("available_seats"));
            }

            if(!found) {

                System.out.println("No Events Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}