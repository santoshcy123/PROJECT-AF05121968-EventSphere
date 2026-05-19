package com.eventsphere.gui;

import java.awt.Color;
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

public class DeleteEventFrame extends JFrame implements ActionListener {

    JLabel titleLabel,
            idLabel;

    JTextField idField;

    JButton deleteButton,
            clearButton;

    public DeleteEventFrame() {

        setTitle("Delete Event");

        setSize(400, 300);

        setLayout(null);

        // Background Color
        getContentPane().setBackground(
                new Color(255, 245, 245));

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Title
        titleLabel = new JLabel("DELETE EVENT");

        titleLabel.setBounds(90, 30, 250, 30);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 22));

        add(titleLabel);

        // Event ID Label
        idLabel = new JLabel("Enter Event ID:");

        idLabel.setBounds(50, 100, 120, 25);

        idLabel.setFont(
                new Font("Arial", Font.BOLD, 14));

        add(idLabel);

        // Event ID Field
        idField = new JTextField();

        idField.setBounds(180, 100, 150, 30);

        add(idField);

        // Delete Button
        deleteButton = new JButton("Delete");

        deleteButton.setBounds(70, 180, 110, 35);

        deleteButton.addActionListener(this);

        deleteButton.setBackground(
                new Color(220, 53, 69));

        deleteButton.setForeground(Color.WHITE);

        deleteButton.setFocusPainted(false);

        add(deleteButton);

        // Clear Button
        clearButton = new JButton("Clear");

        clearButton.setBounds(210, 180, 110, 35);

        clearButton.addActionListener(this);

        clearButton.setBackground(
                new Color(108, 117, 125));

        clearButton.setForeground(Color.WHITE);

        clearButton.setFocusPainted(false);

        add(clearButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Delete Event
        if(e.getSource() == deleteButton) {

            String idText = idField.getText();

            // Validation
            if(idText.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Event ID Cannot Be Empty");

                return;
            }

            try {

                int eventId =
                        Integer.parseInt(idText);

                Connection con =
                        DBConnection.getConnection();

                // First delete related bookings
                String deleteBookings =
                        "DELETE FROM bookings WHERE event_id=?";

                PreparedStatement pst1 =
                        con.prepareStatement(deleteBookings);

                pst1.setInt(1, eventId);

                pst1.executeUpdate();

                // Then delete event
                String deleteEvent =
                        "DELETE FROM events WHERE event_id=?";

                PreparedStatement pst2 =
                        con.prepareStatement(deleteEvent);

                pst2.setInt(1, eventId);

                int rows = pst2.executeUpdate();

                if(rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Event Deleted Successfully");

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Event ID Not Found");
                }

            } catch(Exception ex) {

                JOptionPane.showMessageDialog(this,
                        ex.getMessage());

                ex.printStackTrace();
            }
        }

        // Clear Button
        if(e.getSource() == clearButton) {

            idField.setText("");
        }
    }

    public static void main(String[] args) {

        new DeleteEventFrame();
    }
}