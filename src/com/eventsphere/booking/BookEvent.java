package com.eventsphere.booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class BookEvent {

    public static void bookEvent() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== BOOK EVENT =====");

            System.out.print("Enter User ID: ");
            int userId = sc.nextInt();

            System.out.print("Enter Event ID: ");
            int eventId = sc.nextInt();

            System.out.print("Enter Number of Tickets: ");
            int tickets = sc.nextInt();

            // Get event details
            String eventQuery = "SELECT * FROM events WHERE event_id=?";

            PreparedStatement pst1 = con.prepareStatement(eventQuery);

            pst1.setInt(1, eventId);

            ResultSet rs = pst1.executeQuery();

            if(rs.next()) {

                int availableSeats = rs.getInt("available_seats");
                double price = rs.getDouble("price");

                if(tickets > availableSeats) {

                    System.out.println("Not Enough Seats Available");
                    return;
                }

                double totalAmount = tickets * price;

                // Insert booking
                String bookingQuery =
                        "INSERT INTO bookings(user_id,event_id,tickets,total_amount) VALUES(?,?,?,?)";

                PreparedStatement pst2 = con.prepareStatement(bookingQuery);

                pst2.setInt(1, userId);
                pst2.setInt(2, eventId);
                pst2.setInt(3, tickets);
                pst2.setDouble(4, totalAmount);

                int rows = pst2.executeUpdate();

                if(rows > 0) {

                    // Update seats
                    String updateSeats =
                            "UPDATE events SET available_seats=available_seats-? WHERE event_id=?";

                    PreparedStatement pst3 = con.prepareStatement(updateSeats);

                    pst3.setInt(1, tickets);
                    pst3.setInt(2, eventId);

                    pst3.executeUpdate();

                    System.out.println("Booking Successful");
                    System.out.println("Total Amount: " + totalAmount);

                } else {

                    System.out.println("Booking Failed");
                }

            } else {

                System.out.println("Event Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}