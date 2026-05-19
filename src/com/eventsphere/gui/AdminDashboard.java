package com.eventsphere.gui;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;

public class AdminDashboard extends JFrame implements ActionListener {

    JLabel titleLabel,
            subtitleLabel;

    JButton addButton,
            viewButton,
            updateButton,
            deleteButton,
            bookingButton,
            logoutButton;

    JPanel cardPanel;

    public AdminDashboard() {

        // FRAME
        setTitle("EventSphere - Admin Dashboard");

        setSize(1400, 800);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // MAIN BACKGROUND PANEL
        GradientPanel backgroundPanel =
                new GradientPanel();

        backgroundPanel.setLayout(new BorderLayout());

        // HEADER
        JPanel headerPanel =
                new JPanel();

        headerPanel.setOpaque(false);

        headerPanel.setBorder(
                new EmptyBorder(40, 50, 20, 50));

        headerPanel.setLayout(
                new BoxLayout(
                        headerPanel,
                        BoxLayout.Y_AXIS));

        titleLabel =
                new JLabel("ADMIN DASHBOARD");

        titleLabel.setForeground(Color.WHITE);

        titleLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        42));

        subtitleLabel =
                new JLabel(
                        "Manage your premium event platform");

        subtitleLabel.setForeground(
                new Color(220, 220, 220));

        subtitleLabel.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        18));

        headerPanel.add(titleLabel);

        headerPanel.add(Box.createVerticalStrut(10));

        headerPanel.add(subtitleLabel);

        // CENTER PANEL
        JPanel centerPanel =
                new JPanel(
                        new GridBagLayout());

        centerPanel.setOpaque(false);

        // GLASS CARD PANEL
        cardPanel =
                new RoundedPanel(35);

        cardPanel.setBackground(
                new Color(255, 255, 255, 230));

        cardPanel.setPreferredSize(
                new Dimension(900, 500));

        cardPanel.setLayout(
                new GridLayout(
                        3,
                        2,
                        30,
                        30));

        cardPanel.setBorder(
                new EmptyBorder(
                        40,
                        40,
                        40,
                        40));

        // BUTTONS
        addButton =
                createDashboardButton(
                        "Add Event",
                        "➕",
                        new Color(0, 123, 255));

        viewButton =
                createDashboardButton(
                        "View Events",
                        "📅",
                        new Color(111, 66, 193));

        updateButton =
                createDashboardButton(
                        "Update Event",
                        "✏️",
                        new Color(255, 193, 7));

        deleteButton =
                createDashboardButton(
                        "Delete Event",
                        "🗑",
                        new Color(220, 53, 69));

        bookingButton =
                createDashboardButton(
                        "Booking History",
                        "📖",
                        new Color(40, 167, 69));

        logoutButton =
                createDashboardButton(
                        "Logout",
                        "🚪",
                        new Color(108, 117, 125));

        // ACTIONS
        addButton.addActionListener(this);

        viewButton.addActionListener(this);

        updateButton.addActionListener(this);

        deleteButton.addActionListener(this);

        bookingButton.addActionListener(this);

        logoutButton.addActionListener(this);

        // ADD BUTTONS
        cardPanel.add(addButton);

        cardPanel.add(viewButton);

        cardPanel.add(updateButton);

        cardPanel.add(deleteButton);

        cardPanel.add(bookingButton);

        cardPanel.add(logoutButton);

        centerPanel.add(cardPanel);

        // ADD PANELS
        backgroundPanel.add(
                headerPanel,
                BorderLayout.NORTH);

        backgroundPanel.add(
                centerPanel,
                BorderLayout.CENTER);

        add(backgroundPanel);

        setVisible(true);
    }

    // DASHBOARD BUTTON
    private JButton createDashboardButton(
            String text,
            String icon,
            Color color) {

        JButton button =
                new JButton(
                        "<html><center>"
                                + "<div style='font-size:40px'>"
                                + icon
                                + "</div><br>"
                                + text
                                + "</center></html>");

        button.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        22));

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20));

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e) {

                        button.setBackground(
                                color.brighter());
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e) {

                        button.setBackground(color);
                    }
                });

        return button;
    }

    // ACTIONS
    @Override
    public void actionPerformed(ActionEvent e) {

        // ADD EVENT
        if (e.getSource() == addButton) {

            new AddEventFrame();
        }

        // VIEW EVENTS
        if (e.getSource() == viewButton) {

            new ViewEventsFrame();
        }

        // UPDATE EVENT
        if (e.getSource() == updateButton) {

            new UpdateEventFrame();
        }

        // DELETE EVENT
        if (e.getSource() == deleteButton) {

            new DeleteEventFrame();
        }

        // BOOKING HISTORY
        if (e.getSource() == bookingButton) {

            new BookingHistoryFrame();
        }

        // LOGOUT
        if (e.getSource() == logoutButton) {

            JOptionPane.showMessageDialog(
                    this,
                    "Logged Out Successfully");

            dispose();
        }
    }

    // ROUNDED PANEL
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
                            new Color(0, 123, 255),
                            getWidth(),
                            getHeight(),
                            new Color(111, 66, 193));

            g2.setPaint(gp);

            g2.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight());

            // DESIGN CIRCLES
            g2.setColor(
                    new Color(255, 255, 255, 40));

            g2.fillOval(
                    -100,
                    100,
                    350,
                    350);

            g2.fillOval(
                    1000,
                    500,
                    350,
                    350);

            g2.fillOval(
                    500,
                    -120,
                    300,
                    300);
        }
    }

    // MAIN
    public static void main(String[] args) {

        try {

            FlatDarkLaf.setup();

            UIManager.put(
                    "Button.arc",
                    25);

            UIManager.put(
                    "Component.arc",
                    20);

            UIManager.put(
                    "TextComponent.arc",
                    20);

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(
                () -> new AdminDashboard());
    }
}