package com.eventsphere.admin;

import java.util.Scanner;

import com.eventsphere.event.AddEvent;
import com.eventsphere.event.DeleteEvent;
import com.eventsphere.event.UpdateEvent;
import com.eventsphere.event.ViewEvents;

public class AdminMenu {

    public static void adminPanel() {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== ADMIN PANEL =====");

            System.out.println("1. Add Event");
            System.out.println("2. View Events");
            System.out.println("3. Update Event");
            System.out.println("4. Delete Event");
            System.out.println("5. Logout");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:
                AddEvent.addEvent();
                break;

            case 2:
                ViewEvents.viewAllEvents();
                break;

            case 3:
                UpdateEvent.updateEvent();
                break;

            case 4:
                DeleteEvent.deleteEvent();
                break;

            case 5:
                System.out.println("Admin Logged Out");
                return;

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}