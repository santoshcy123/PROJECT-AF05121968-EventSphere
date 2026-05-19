package com.eventsphere.event;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import com.eventsphere.db.DBConnection;

public class DeleteEvent {

    public static void deleteEvent() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("===== DELETE EVENT =====");

            System.out.print("Enter Event ID to Delete: ");

            int eventId = sc.nextInt();

            String query = "DELETE FROM events WHERE event_id=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, eventId);

            int rows = pst.executeUpdate();

            if(rows > 0) {

                System.out.println("Event Deleted Successfully");

            } else {

                System.out.println("Event ID Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}