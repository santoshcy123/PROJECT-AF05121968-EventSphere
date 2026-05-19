package com.eventsphere.gui;

import com.eventsphere.db.DBConnection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewEventsFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    JScrollPane scrollPane;

    JLabel titleLabel;

    public ViewEventsFrame() {

        // FRAME
        setTitle("View Events");

        setSize(1000, 600);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        getContentPane().setBackground(
                new Color(245, 247, 250));

        // TOP PANEL
        JPanel topPanel =
                new JPanel();

        topPanel.setBackground(
                new Color(0, 123, 255));

        topPanel.setBorder(
                new EmptyBorder(
                        20,
                        20,
                        20,
                        20));

        // TITLE
        titleLabel =
                new JLabel("VIEW EVENTS");

        titleLabel.setForeground(Color.WHITE);

        titleLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        28));

        topPanel.add(titleLabel);

        add(topPanel,
                BorderLayout.NORTH);

        // TABLE COLUMNS
        String[] columns = {

                "Event ID",
                "Event Name",
                "Category",
                "Date",
                "Venue",
                "Price",
                "Seats"
        };

        model =
                new DefaultTableModel(columns, 0);

        table =
                new JTable(model);

        // TABLE STYLE
        table.setRowHeight(35);

        table.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        14));

        table.setBackground(Color.WHITE);

        table.setForeground(Color.BLACK);

        table.setGridColor(
                new Color(220, 220, 220));

        table.setSelectionBackground(
                new Color(0, 123, 255));

        table.setSelectionForeground(Color.WHITE);

        // TABLE HEADER
        JTableHeader header =
                table.getTableHeader();

        header.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        15));

        header.setBackground(
                new Color(0, 123, 255));

        header.setForeground(Color.WHITE);

        header.setPreferredSize(
                new Dimension(
                        header.getWidth(),
                        40));

        // SCROLL PANE
        scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20));

        add(scrollPane,
                BorderLayout.CENTER);

        // LOAD DATA
        loadEvents();

        setVisible(true);
    }

    // LOAD EVENTS
    public void loadEvents() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM events";

            PreparedStatement pst =
                    con.prepareStatement(query);

            ResultSet rs =
                    pst.executeQuery();

            while (rs.next()) {

                Object[] row = {

                        rs.getInt("event_id"),

                        rs.getString("event_name"),

                        rs.getString("category"),

                        rs.getString("event_date"),

                        rs.getString("venue"),

                        "₹ " + rs.getDouble("price"),

                        rs.getInt("available_seats")
                };

                model.addRow(row);
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                () -> new ViewEventsFrame());
    }
}