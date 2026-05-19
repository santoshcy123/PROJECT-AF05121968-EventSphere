package com.eventsphere.gui;

import com.eventsphere.db.DBConnection;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookingHistoryFrame extends JFrame {

    private JTable table;

    private DefaultTableModel model;

    public BookingHistoryFrame() {

        setTitle("EventSphere - Booking History");

        setSize(1400, 750);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        GradientPanel mainPanel = new GradientPanel();

        mainPanel.setLayout(new BorderLayout());

        // TOP PANEL
        JPanel topPanel = new JPanel();

        topPanel.setOpaque(false);

        topPanel.setBorder(
                new EmptyBorder(30, 40, 20, 40));

        topPanel.setLayout(
                new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Booking History");

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 36));

        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
                "Manage and monitor all event bookings");

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        subtitle.setForeground(
                new Color(220, 220, 220));

        topPanel.add(title);

        topPanel.add(Box.createVerticalStrut(10));

        topPanel.add(subtitle);

        // TABLE CARD
        RoundedPanel tableCard = new RoundedPanel(35);

        tableCard.setBackground(
                new Color(24, 24, 36, 230));

        tableCard.setLayout(new BorderLayout());

        tableCard.setBorder(
                new EmptyBorder(30, 30, 30, 30));

        // TABLE
        String[] columns = {

                "Booking ID",
                "User ID",
                "Event ID",
                "Tickets",
                "Total Amount",
                "Booking Date"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        // TABLE DESIGN
        table.setRowHeight(38);

        table.setFont(
                new Font("Segoe UI", Font.PLAIN, 15));

        table.setForeground(Color.WHITE);

        table.setBackground(
                new Color(35, 35, 50));

        table.setSelectionBackground(
                new Color(99, 102, 241));

        table.setSelectionForeground(Color.WHITE);

        table.setGridColor(
                new Color(60, 60, 80));

        table.setShowGrid(true);

        table.setIntercellSpacing(
                new Dimension(0, 1));

        // HEADER DESIGN
        JTableHeader header = table.getTableHeader();

        header.setFont(
                new Font("Segoe UI", Font.BOLD, 16));

        header.setBackground(
                new Color(79, 70, 229));

        header.setForeground(Color.WHITE);

        header.setPreferredSize(
                new Dimension(header.getWidth(), 45));

        // SCROLL PANE
        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        scrollPane.getViewport().setBackground(
                new Color(35, 35, 50));

        tableCard.add(scrollPane, BorderLayout.CENTER);

        // CENTER WRAPPER
        JPanel centerWrapper =
                new JPanel(new BorderLayout());

        centerWrapper.setOpaque(false);

        centerWrapper.setBorder(
                new EmptyBorder(0, 40, 40, 40));

        centerWrapper.add(tableCard, BorderLayout.CENTER);

        // ADD COMPONENTS
        mainPanel.add(topPanel, BorderLayout.NORTH);

        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        // LOAD DATA
        loadBookings();

        setVisible(true);
    }

    // LOAD BOOKINGS
    private void loadBookings() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM bookings";

            PreparedStatement pst =
                    con.prepareStatement(query);

            ResultSet rs =
                    pst.executeQuery();

            while (rs.next()) {

                Object[] row = {

                        rs.getInt("booking_id"),

                        rs.getInt("user_id"),

                        rs.getInt("event_id"),

                        rs.getInt("tickets"),

                        "₹ " + rs.getDouble("total_amount"),

                        rs.getString("booking_date")
                };

                model.addRow(row);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

            e.printStackTrace();
        }
    }

    // CUSTOM ROUNDED PANEL
    class RoundedPanel extends JPanel {

        private int radius;

        RoundedPanel(int radius) {

            this.radius = radius;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 =
                    (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(getBackground());

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // GRADIENT BACKGROUND
    class GradientPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 =
                    (Graphics2D) g;

            GradientPaint gp =
                    new GradientPaint(
                            0,
                            0,
                            new Color(79, 70, 229),
                            getWidth(),
                            getHeight(),
                            new Color(139, 92, 246));

            g2.setPaint(gp);

            g2.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight());
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        try {

            FlatDarkLaf.setup();

            UIManager.put("Button.arc", 25);

            UIManager.put("Component.arc", 20);

            UIManager.put("TextComponent.arc", 20);

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(
                () -> new BookingHistoryFrame());
    }
}