package com.eventsphere.gui;

import com.eventsphere.db.DBConnection;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AddEventFrame extends JFrame implements ActionListener {

    private JTextField nameField;
    private JTextField categoryField;
    private JTextField dateField;
    private JTextField venueField;
    private JTextField priceField;
    private JTextField seatsField;

    private JButton addButton;
    private JButton clearButton;

    public AddEventFrame() {

        setTitle("EventSphere - Add Event");
        setSize(1200, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setUndecorated(false);

        // MAIN PANEL
        GradientPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new BorderLayout());

        // LEFT PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setPreferredSize(new Dimension(450, 720));
        leftPanel.setLayout(new GridBagLayout());

        JLabel branding = new JLabel("<html><center>EVENT<br>SPHERE</center></html>");
        branding.setForeground(Color.WHITE);
        branding.setFont(new Font("Segoe UI", Font.BOLD, 52));

        JLabel subtitle = new JLabel("Create Amazing Events");
        subtitle.setForeground(new Color(220, 220, 220));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 22));

        JPanel brandingBox = new JPanel();
        brandingBox.setOpaque(false);
        brandingBox.setLayout(new BoxLayout(brandingBox, BoxLayout.Y_AXIS));

        branding.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandingBox.add(branding);
        brandingBox.add(Box.createVerticalStrut(20));
        brandingBox.add(subtitle);

        leftPanel.add(brandingBox);

        // RIGHT PANEL
        RoundedPanel formPanel = new RoundedPanel(35);
        formPanel.setBackground(new Color(24, 24, 36, 230));
        formPanel.setPreferredSize(new Dimension(500, 620));
        formPanel.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setOpaque(false);
        topPanel.setBorder(new EmptyBorder(30, 40, 10, 40));
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Add New Event");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(Color.WHITE);

        JLabel desc = new JLabel("Fill all details carefully");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        desc.setForeground(new Color(180, 180, 180));

        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(desc);

        // FORM
        JPanel fieldsPanel = new JPanel();
        fieldsPanel.setOpaque(false);
        fieldsPanel.setBorder(new EmptyBorder(10, 40, 20, 40));
        fieldsPanel.setLayout(new GridLayout(6, 1, 0, 18));

        nameField = createModernField("Event Name");
        categoryField = createModernField("Category");
        dateField = createModernField("Date (yyyy-MM-dd)");
        venueField = createModernField("Venue");
        priceField = createModernField("Price");
        seatsField = createModernField("Available Seats");

        fieldsPanel.add(nameField);
        fieldsPanel.add(categoryField);
        fieldsPanel.add(dateField);
        fieldsPanel.add(venueField);
        fieldsPanel.add(priceField);
        fieldsPanel.add(seatsField);

        // BUTTONS
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setOpaque(false);

        addButton = createModernButton("Add Event", new Color(99, 102, 241));
        clearButton = createModernButton("Clear", new Color(239, 68, 68));

        addButton.addActionListener(this);
        clearButton.addActionListener(this);

        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);

        formPanel.add(topPanel, BorderLayout.NORTH);
        formPanel.add(fieldsPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);

        // CENTER CONTAINER
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        centerWrapper.add(formPanel);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    // MODERN TEXT FIELD
    private JTextField createModernField(String hint) {

        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(350, 50));

        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);

        field.setBackground(new Color(40, 40, 55));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 95), 2),
                new EmptyBorder(12, 18, 12, 18)));

        field.setText(hint);
        field.setForeground(Color.GRAY);

        field.addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {

                if (field.getText().equals(hint)) {
                    field.setText("");
                    field.setForeground(Color.WHITE);
                }

                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(99, 102, 241), 2),
                        new EmptyBorder(12, 18, 12, 18)));
            }

            @Override
            public void focusLost(FocusEvent e) {

                if (field.getText().isEmpty()) {
                    field.setText(hint);
                    field.setForeground(Color.GRAY);
                }

                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(70, 70, 95), 2),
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

        if (e.getSource() == clearButton) {

            clearFields();
        }

        if (e.getSource() == addButton) {

            try {

                String name = getFieldValue(nameField, "Event Name");
                String category = getFieldValue(categoryField, "Category");
                String dateText = getFieldValue(dateField, "Date (yyyy-MM-dd)");
                String venue = getFieldValue(venueField, "Venue");

                double price = Double.parseDouble(getFieldValue(priceField, "Price"));

                int seats = Integer.parseInt(getFieldValue(seatsField, "Available Seats"));

                LocalDate.parse(dateText, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

                Connection con = DBConnection.getConnection();

                String query = "INSERT INTO events(event_name, category, event_date, venue, price, available_seats) VALUES(?,?,?,?,?,?)";

                PreparedStatement pst = con.prepareStatement(query);

                pst.setString(1, name);
                pst.setString(2, category);
                pst.setString(3, dateText);
                pst.setString(4, venue);
                pst.setDouble(5, price);
                pst.setInt(6, seats);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Event Added Successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Failed To Add Event",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Price and Seats must be numbers");

            } catch (DateTimeParseException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Date Format\nUse yyyy-MM-dd");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage());
            }
        }
    }

    private String getFieldValue(JTextField field, String hint) {

        String text = field.getText().trim();

        if (text.isEmpty() || text.equals(hint)) {

            throw new RuntimeException(hint + " is required");
        }

        return text;
    }

    private void clearFields() {

        resetField(nameField, "Event Name");
        resetField(categoryField, "Category");
        resetField(dateField, "Date (yyyy-MM-dd)");
        resetField(venueField, "Venue");
        resetField(priceField, "Price");
        resetField(seatsField, "Available Seats");
    }

    private void resetField(JTextField field, String hint) {

        field.setText(hint);
        field.setForeground(Color.GRAY);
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

            Graphics2D g2 = (Graphics2D) g.create();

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

            Graphics2D g2 = (Graphics2D) g;

            GradientPaint gp = new GradientPaint(
                    0,
                    0,
                    new Color(79, 70, 229),
                    getWidth(),
                    getHeight(),
                    new Color(139, 92, 246));

            g2.setPaint(gp);

            g2.fillRect(0, 0, getWidth(), getHeight());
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

        SwingUtilities.invokeLater(() -> new AddEventFrame());
    }
}