package com.eventsphere.event;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class AddEvent {

    public static void addEvent() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== ADD EVENT =====");

            System.out.print("Enter Event Name: ");
            String eventName = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Event Date (YYYY-MM-DD): ");
            String eventDate = sc.nextLine();

            System.out.print("Enter Venue: ");
            String venue = sc.nextLine();

            System.out.print("Enter Ticket Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Available Seats: ");
            int seats = sc.nextInt();

            // Validation
            if(eventName.isEmpty() || category.isEmpty()
                    || eventDate.isEmpty() || venue.isEmpty()) {

                System.out.println("Fields Cannot Be Empty");
                return;
            }

            String query = "INSERT INTO events(event_name,category,event_date,venue,price,available_seats) VALUES(?,?,?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, eventName);
            pst.setString(2, category);
            pst.setString(3, eventDate);
            pst.setString(4, venue);
            pst.setDouble(5, price);
            pst.setInt(6, seats);

            int rows = pst.executeUpdate();

            if(rows > 0) {
                System.out.println("Event Added Successfully");
            }
            else {
                System.out.println("Failed to Add Event");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}