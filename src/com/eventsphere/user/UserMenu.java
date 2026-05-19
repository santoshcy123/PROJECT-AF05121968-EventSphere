package com.eventsphere.user;

import java.util.Scanner;

import com.eventsphere.booking.BookEvent;
import com.eventsphere.booking.CancelBooking;
import com.eventsphere.booking.ViewBookings;
import com.eventsphere.event.SearchEvent;
import com.eventsphere.event.ViewEvents;

public class UserMenu {

    public static void userPanel() {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== USER PANEL =====");

            System.out.println("1. View Events");
            System.out.println("2. Search Events");
            System.out.println("3. Book Event");
            System.out.println("4. View Booking History");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Logout");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

            case 1:
                ViewEvents.viewAllEvents();
                break;

            case 2:
                SearchEvent.searchEvent();
                break;

            case 3:
                BookEvent.bookEvent();
                break;

            case 4:
                ViewBookings.viewBookings();
                break;

            case 5:
                CancelBooking.cancelBooking();
                break;

            case 6:
                System.out.println("User Logged Out");
                return;

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}