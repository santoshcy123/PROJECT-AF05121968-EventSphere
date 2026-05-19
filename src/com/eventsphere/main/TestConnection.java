package com.eventsphere.main;

import java.sql.Connection;
import com.eventsphere.db.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if(con != null) {
            System.out.println("Connection Successful");
        }
    }
}