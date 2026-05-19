package com.eventsphere.gui;

import com.eventsphere.db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SearchEventFrame extends JFrame implements ActionListener {

    JLabel titleLabel, searchLabel;

    JTextField searchField;

    JButton searchButton, clearButton;

    JTable table;

    DefaultTableModel model;

    JScrollPane scrollPane;

    public SearchEventFrame() {

        setTitle("Search Events");

        setSize(950, 550);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(Color.WHITE);

        // TITLE
        titleLabel = new JLabel("SEARCH EVENTS");

        titleLabel.setBounds(320, 20, 350, 40);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 28));

        add(titleLabel);

        // LABEL
        searchLabel =
                new JLabel("Enter Event Name:");

        searchLabel.setBounds(50, 90, 200, 35);

        searchLabel.setFont(
                new Font("Arial", Font.PLAIN, 18));

        add(searchLabel);

        // TEXTFIELD
        searchField =
                new JTextField();

        searchField.setBounds(250, 90, 300, 40);

        searchField.setFont(
                new Font("Arial", Font.PLAIN, 18));

        add(searchField);

        // SEARCH BUTTON
        searchButton =
                new JButton("Search");

        searchButton.setBounds(580, 90, 120, 40);

        searchButton.setBackground(
                new Color(0, 123, 255));

        searchButton.setForeground(Color.WHITE);

        searchButton.setFocusPainted(false);

        searchButton.addActionListener(this);

        add(searchButton);

        // CLEAR BUTTON
        clearButton =
                new JButton("Clear");

        clearButton.setBounds(730, 90, 120, 40);

        clearButton.setBackground(
                new Color(220, 53, 69));

        clearButton.setForeground(Color.WHITE);

        clearButton.setFocusPainted(false);

        clearButton.addActionListener(this);

        add(clearButton);

        // TABLE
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

        table.setRowHeight(30);

        scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(40, 170, 850, 280);

        add(scrollPane);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // SEARCH
        if (e.getSource() == searchButton) {

            String keyword =
                    searchField.getText().trim();

            if (keyword.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter Event Name");

                return;
            }

            try {

                model.setRowCount(0);

                Connection con =
                        DBConnection.getConnection();

                String query =
                        "SELECT * FROM events WHERE event_name LIKE ?";

                PreparedStatement pst =
                        con.prepareStatement(query);

                pst.setString(
                        1,
                        "%" + keyword + "%");

                ResultSet rs =
                        pst.executeQuery();

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    model.addRow(new Object[] {

                            rs.getInt("event_id"),

                            rs.getString("event_name"),

                            rs.getString("category"),

                            rs.getString("event_date"),

                            rs.getString("venue"),

                            rs.getDouble("price"),

                            rs.getInt("available_seats")
                    });
                }

                if (!found) {

                    JOptionPane.showMessageDialog(
                            this,
                            "No Events Found");
                }

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        }

        // CLEAR
        if (e.getSource() == clearButton) {

            searchField.setText("");

            model.setRowCount(0);
        }
    }

    public static void main(String[] args) {

        new SearchEventFrame();
    }
}