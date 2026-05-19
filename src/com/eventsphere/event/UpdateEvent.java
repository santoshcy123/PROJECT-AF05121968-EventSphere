package com.eventsphere.event;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class UpdateEvent {

    public static void updateEvent() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== UPDATE EVENT =====");

            System.out.print("Enter Event ID to Update: ");
            int eventId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Event Name: ");
            String eventName = sc.nextLine();

            System.out.print("Enter New Category: ");
            String category = sc.nextLine();

            System.out.print("Enter New Date (YYYY-MM-DD): ");
            String eventDate = sc.nextLine();

            System.out.print("Enter New Venue: ");
            String venue = sc.nextLine();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter New Available Seats: ");
            int seats = sc.nextInt();

            String query = "UPDATE events SET event_name=?, category=?, event_date=?, venue=?, price=?, available_seats=? WHERE event_id=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, eventName);
            pst.setString(2, category);
            pst.setString(3, eventDate);
            pst.setString(4, venue);
            pst.setDouble(5, price);
            pst.setInt(6, seats);
            pst.setInt(7, eventId);

            int rows = pst.executeUpdate();

            if(rows > 0) {

                System.out.println("Event Updated Successfully");

            } else {

                System.out.println("Event ID Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}