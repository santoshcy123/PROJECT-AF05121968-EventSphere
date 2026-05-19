package com.eventsphere.main;

import java.util.Scanner;

import com.eventsphere.admin.AdminLogin;
import com.eventsphere.user.ForgotPassword;
import com.eventsphere.user.UserLogin;
import com.eventsphere.user.UserRegistration;

public class MainMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== EVENT MANAGEMENT SYSTEM =====");

            System.out.println("1. User Registration");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Forgot Password");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

            case 1:
                UserRegistration.registerUser();
                break;

            case 2:
                UserLogin.loginUser();
                break;

            case 3:
                AdminLogin.loginAdmin();
                break;

            case 4:
                ForgotPassword.resetPassword();
                break;

            case 5:
                System.out.println("Thank You");
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}