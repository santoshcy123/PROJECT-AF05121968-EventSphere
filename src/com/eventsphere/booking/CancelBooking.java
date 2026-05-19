package com.eventsphere.booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class CancelBooking {

    public static void cancelBooking() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== CANCEL BOOKING =====");

            System.out.print("Enter Booking ID: ");

            int bookingId = sc.nextInt();

            // Get booking details
            String selectQuery =
                    "SELECT * FROM bookings WHERE booking_id=?";

            PreparedStatement pst1 =
                    con.prepareStatement(selectQuery);

            pst1.setInt(1, bookingId);

            ResultSet rs = pst1.executeQuery();

            if(rs.next()) {

                int eventId = rs.getInt("event_id");
                int tickets = rs.getInt("tickets");

                // Delete booking
                String deleteQuery =
                        "DELETE FROM bookings WHERE booking_id=?";

                PreparedStatement pst2 =
                        con.prepareStatement(deleteQuery);

                pst2.setInt(1, bookingId);

                int rows = pst2.executeUpdate();

                if(rows > 0) {

                    // Restore seats
                    String updateSeats =
                            "UPDATE events SET available_seats=available_seats+? WHERE event_id=?";

                    PreparedStatement pst3 =
                            con.prepareStatement(updateSeats);

                    pst3.setInt(1, tickets);
                    pst3.setInt(2, eventId);

                    pst3.executeUpdate();

                    System.out.println("Booking Cancelled Successfully");

                } else {

                    System.out.println("Cancellation Failed");
                }

            } else {

                System.out.println("Booking ID Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}