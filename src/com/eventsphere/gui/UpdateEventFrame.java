package com.eventsphere.gui;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.eventsphere.db.DBConnection;

public class UpdateEventFrame extends JFrame implements ActionListener {

    JLabel titleLabel,
            idLabel,
            nameLabel,
            categoryLabel,
            dateLabel,
            venueLabel,
            priceLabel,
            seatsLabel;

    JTextField idField,
            nameField,
            categoryField,
            dateField,
            venueField,
            priceField,
            seatsField;

    JButton updateButton,
            clearButton;

    public UpdateEventFrame() {

        setTitle("Update Event");

        setSize(500, 550);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Title
        titleLabel = new JLabel("UPDATE EVENT");

        titleLabel.setBounds(140, 20, 250, 30);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 22));

        add(titleLabel);

        // Event ID
        idLabel = new JLabel("Event ID:");

        idLabel.setBounds(50, 80, 120, 25);

        add(idLabel);

        idField = new JTextField();

        idField.setBounds(180, 80, 200, 25);

        add(idField);

        // Event Name
        nameLabel = new JLabel("Event Name:");

        nameLabel.setBounds(50, 120, 120, 25);

        add(nameLabel);

        nameField = new JTextField();

        nameField.setBounds(180, 120, 200, 25);

        add(nameField);

        // Category
        categoryLabel = new JLabel("Category:");

        categoryLabel.setBounds(50, 160, 120, 25);

        add(categoryLabel);

        categoryField = new JTextField();

        categoryField.setBounds(180, 160, 200, 25);

        add(categoryField);

        // Date
        dateLabel = new JLabel("Date:");

        dateLabel.setBounds(50, 200, 120, 25);

        add(dateLabel);

        dateField = new JTextField();

        dateField.setBounds(180, 200, 200, 25);

        add(dateField);

        // Venue
        venueLabel = new JLabel("Venue:");

        venueLabel.setBounds(50, 240, 120, 25);

        add(venueLabel);

        venueField = new JTextField();

        venueField.setBounds(180, 240, 200, 25);

        add(venueField);

        // Price
        priceLabel = new JLabel("Price:");

        priceLabel.setBounds(50, 280, 120, 25);

        add(priceLabel);

        priceField = new JTextField();

        priceField.setBounds(180, 280, 200, 25);

        add(priceField);

        // Seats
        seatsLabel = new JLabel("Available Seats:");

        seatsLabel.setBounds(50, 320, 120, 25);

        add(seatsLabel);

        seatsField = new JTextField();

        seatsField.setBounds(180, 320, 200, 25);

        add(seatsField);

        // Update Button
        updateButton = new JButton("Update Event");

        updateButton.setBounds(80, 400, 140, 35);

        updateButton.addActionListener(this);

        add(updateButton);

        // Clear Button
        clearButton = new JButton("Clear");

        clearButton.setBounds(240, 400, 140, 35);

        clearButton.addActionListener(this);

        add(clearButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Update Event
        if(e.getSource() == updateButton) {

            String idText = idField.getText();

            String name = nameField.getText();

            String category =
                    categoryField.getText();

            String date = dateField.getText();

            String venue = venueField.getText();

            String priceText =
                    priceField.getText();

            String seatsText =
                    seatsField.getText();

            // Validation
            if(idText.isEmpty()
                    || name.isEmpty()
                    || category.isEmpty()
                    || date.isEmpty()
                    || venue.isEmpty()
                    || priceText.isEmpty()
                    || seatsText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Fields Cannot Be Empty");

                return;
            }

            try {

                int eventId =
                        Integer.parseInt(idText);

                double price =
                        Double.parseDouble(priceText);

                int seats =
                        Integer.parseInt(seatsText);

                Connection con =
                        DBConnection.getConnection();

                String query =
                        "UPDATE events SET event_name=?, category=?, event_date=?, venue=?, price=?, available_seats=? WHERE event_id=?";

                PreparedStatement pst =
                        con.prepareStatement(query);

                pst.setString(1, name);

                pst.setString(2, category);

                pst.setString(3, date);

                pst.setString(4, venue);

                pst.setDouble(5, price);

                pst.setInt(6, seats);

                pst.setInt(7, eventId);

                int rows = pst.executeUpdate();

                if(rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Event Updated Successfully");

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Event ID Not Found");
                }

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");

                ex.printStackTrace();
            }
        }

        // Clear Button
        if(e.getSource() == clearButton) {

            idField.setText("");

            nameField.setText("");

            categoryField.setText("");

            dateField.setText("");

            venueField.setText("");

            priceField.setText("");

            seatsField.setText("");
        }
    }

    public static void main(String[] args) {

        new UpdateEventFrame();
    }
}