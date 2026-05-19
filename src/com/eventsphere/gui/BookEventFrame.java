package com.eventsphere.gui;

import com.eventsphere.db.DBConnection;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookEventFrame extends JFrame implements ActionListener {

    private JTextField userIdField;
    private JTextField eventIdField;
    private JTextField ticketsField;

    private JButton bookButton;
    private JButton clearButton;

    public BookEventFrame() {

        setTitle("EventSphere - Book Event");
        setSize(1200, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        GradientPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout());

        // LEFT SIDE
        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setPreferredSize(new Dimension(450, 720));
        leftPanel.setLayout(new GridBagLayout());

        JPanel brandingBox = new JPanel();
        brandingBox.setOpaque(false);
        brandingBox.setLayout(new BoxLayout(brandingBox, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("<html><center>BOOK<br>EVENT</center></html>");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 58));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Reserve your event tickets instantly");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        sub.setForeground(new Color(230, 230, 230));
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandingBox.add(logo);
        brandingBox.add(Box.createVerticalStrut(20));
        brandingBox.add(sub);

        leftPanel.add(brandingBox);

        // RIGHT SIDE CARD
        RoundedPanel card = new RoundedPanel(35);
        card.setBackground(new Color(24, 24, 36, 230));
        card.setPreferredSize(new Dimension(500, 580));
        card.setLayout(new BorderLayout());

        // TOP SECTION
        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setBorder(new EmptyBorder(35, 40, 10, 40));
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Book Event");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(Color.WHITE);

        JLabel desc = new JLabel("Enter booking details carefully");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        desc.setForeground(new Color(190, 190, 190));

        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(desc);

        // FORM PANEL
        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setBorder(new EmptyBorder(20, 40, 20, 40));
        formPanel.setLayout(new GridLayout(3, 1, 0, 20));

        userIdField = createModernField("User ID");
        eventIdField = createModernField("Event ID");
        ticketsField = createModernField("Number of Tickets");

        formPanel.add(userIdField);
        formPanel.add(eventIdField);
        formPanel.add(ticketsField);

        // BUTTONS
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        bookButton = createModernButton(
                "Book Now",
                new Color(99, 102, 241));

        clearButton = createModernButton(
                "Clear",
                new Color(239, 68, 68));

        bookButton.addActionListener(this);
        clearButton.addActionListener(this);

        buttonPanel.add(bookButton);
        buttonPanel.add(clearButton);

        card.add(topPanel, BorderLayout.NORTH);
        card.add(formPanel, BorderLayout.CENTER);
        card.add(buttonPanel, BorderLayout.SOUTH);

        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.add(card);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    // MODERN TEXT FIELD
    private JTextField createModernField(String hint) {

        JTextField field = new JTextField();

        field.setPreferredSize(new Dimension(350, 55));

        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        field.setForeground(Color.GRAY);

        field.setBackground(new Color(40, 40, 55));

        field.setCaretColor(Color.WHITE);

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 95), 2),
                new EmptyBorder(12, 18, 12, 18)));

        field.setText(hint);

        field.addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {

                if (field.getText().equals(hint)) {

                    field.setText("");
                    field.setForeground(Color.WHITE);
                }

                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(99, 102, 241), 2),
                        new EmptyBorder(12, 18, 12, 18)));
            }

            @Override
            public void focusLost(FocusEvent e) {

                if (field.getText().isEmpty()) {

                    field.setText(hint);
                    field.setForeground(Color.GRAY);
                }

                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(70, 70, 95), 2),
                        new EmptyBorder(12, 18, 12, 18)));
            }
        });

        return field;
    }

    // MODERN BUTTON
    private JButton createModernButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setPreferredSize(new Dimension(170, 50));

        button.setFont(new Font("Segoe UI", Font.BOLD, 16));

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(BorderFactory.createEmptyBorder());

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setBackground(color.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setBackground(color);
            }
        });

        return button;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // BOOK EVENT
        if (e.getSource() == bookButton) {

            try {

                String userText = getFieldValue(
                        userIdField,
                        "User ID");

                String eventText = getFieldValue(
                        eventIdField,
                        "Event ID");

                String ticketText = getFieldValue(
                        ticketsField,
                        "Number of Tickets");

                int userId = Integer.parseInt(userText);
                int eventId = Integer.parseInt(eventText);
                int tickets = Integer.parseInt(ticketText);

                Connection con =
                        DBConnection.getConnection();

                String selectQuery =
                        "SELECT * FROM events WHERE event_id=?";

                PreparedStatement pst1 =
                        con.prepareStatement(selectQuery);

                pst1.setInt(1, eventId);

                ResultSet rs =
                        pst1.executeQuery();

                if (rs.next()) {

                    int availableSeats =
                            rs.getInt("available_seats");

                    double price =
                            rs.getDouble("price");

                    if (tickets > availableSeats) {

                        JOptionPane.showMessageDialog(
                                this,
                                "Not Enough Seats Available");

                        return;
                    }

                    double totalAmount =
                            tickets * price;

                    // INSERT BOOKING
                    String bookingQuery =
                            "INSERT INTO bookings(user_id,event_id,tickets,total_amount) VALUES(?,?,?,?)";

                    PreparedStatement pst2 =
                            con.prepareStatement(bookingQuery);

                    pst2.setInt(1, userId);
                    pst2.setInt(2, eventId);
                    pst2.setInt(3, tickets);
                    pst2.setDouble(4, totalAmount);

                    int rows =
                            pst2.executeUpdate();

                    if (rows > 0) {

                        // UPDATE SEATS
                        String updateSeats =
                                "UPDATE events SET available_seats=available_seats-? WHERE event_id=?";

                        PreparedStatement pst3 =
                                con.prepareStatement(updateSeats);

                        pst3.setInt(1, tickets);
                        pst3.setInt(2, eventId);

                        pst3.executeUpdate();

                        JOptionPane.showMessageDialog(
                                this,
                                "Booking Successful!\n\nTotal Amount: ₹"
                                        + totalAmount);

                        clearFields();

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Booking Failed");
                    }

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Event Not Found");
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid numeric values");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());

                ex.printStackTrace();
            }
        }

        // CLEAR
        if (e.getSource() == clearButton) {

            clearFields();
        }
    }

    private String getFieldValue(
            JTextField field,
            String hint) {

        String text = field.getText().trim();

        if (text.isEmpty() || text.equals(hint)) {

            throw new RuntimeException(
                    hint + " is required");
        }

        return text;
    }

    private void clearFields() {

        resetField(userIdField, "User ID");
        resetField(eventIdField, "Event ID");
        resetField(ticketsField, "Number of Tickets");
    }

    private void resetField(
            JTextField field,
            String hint) {

        field.setText(hint);
        field.setForeground(Color.GRAY);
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

    // MAIN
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
                () -> new BookEventFrame());
    }
}