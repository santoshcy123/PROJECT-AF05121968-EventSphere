package com.eventsphere.gui;

import com.eventsphere.db.DBConnection;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegistrationFrame extends JFrame implements ActionListener {

    private JTextField nameField,
            emailField,
            phoneField,
            userField;

    private JPasswordField passField;

    private JButton registerButton,
            clearButton;

    private JCheckBox showPassword;

    public RegistrationFrame() {

        setTitle("EventSphere Registration");

        setSize(1500, 850);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        AnimatedBackground mainPanel =
                new AnimatedBackground();

        mainPanel.setLayout(new BorderLayout());

        // LEFT GRAPHICS PANEL
        JPanel leftPanel = new JPanel();

        leftPanel.setOpaque(false);

        leftPanel.setPreferredSize(
                new Dimension(700, 850));

        leftPanel.setLayout(
                new GridBagLayout());

        JPanel branding =
                new JPanel();

        branding.setOpaque(false);

        branding.setLayout(
                new BoxLayout(
                        branding,
                        BoxLayout.Y_AXIS));

        JLabel logo =
                new JLabel(
                        "<html><center>JOIN<br>EVENTSPHERE</center></html>");

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font("Segoe UI", Font.BOLD, 72));

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle =
                new JLabel(
                        "Create Your Account & Explore Premium Events");

        subtitle.setForeground(
                new Color(235, 235, 235));

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 24));

        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel miniText =
                new JLabel(
                        "Modern • Secure • Interactive");

        miniText.setForeground(
                new Color(210, 210, 210));

        miniText.setFont(
                new Font("Segoe UI", Font.PLAIN, 18));

        miniText.setAlignmentX(Component.CENTER_ALIGNMENT);

        branding.add(logo);

        branding.add(Box.createVerticalStrut(25));

        branding.add(subtitle);

        branding.add(Box.createVerticalStrut(15));

        branding.add(miniText);

        leftPanel.add(branding);

        // RIGHT GLASS CARD
        GlassCard registerCard =
                new GlassCard(40);

        registerCard.setPreferredSize(
                new Dimension(550, 700));

        registerCard.setLayout(
                new BorderLayout());

        // TOP SECTION
        JPanel topPanel =
                new JPanel();

        topPanel.setOpaque(false);

        topPanel.setBorder(
                new EmptyBorder(40, 45, 20, 45));

        topPanel.setLayout(
                new BoxLayout(
                        topPanel,
                        BoxLayout.Y_AXIS));

        JLabel title =
                new JLabel("Create Account");

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 38));

        title.setForeground(Color.WHITE);

        JLabel desc =
                new JLabel(
                        "Register to access EventSphere");

        desc.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        desc.setForeground(
                new Color(220, 220, 220));

        topPanel.add(title);

        topPanel.add(Box.createVerticalStrut(10));

        topPanel.add(desc);

        // FORM PANEL
        JPanel formPanel =
                new JPanel();

        formPanel.setOpaque(false);

        formPanel.setBorder(
                new EmptyBorder(10, 45, 10, 45));

        formPanel.setLayout(
                new GridLayout(7, 1, 0, 20));

        nameField =
                createModernField("Full Name");

        emailField =
                createModernField("Email Address");

        phoneField =
                createModernField("Phone Number");

        userField =
                createModernField("Username");

        passField =
                createPasswordField("Password");

        showPassword =
                new JCheckBox("Show Password");

        showPassword.setOpaque(false);

        showPassword.setForeground(Color.WHITE);

        showPassword.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {

                passField.setEchoChar((char) 0);

            } else {

                passField.setEchoChar('•');
            }
        });

        // BUTTONS
        registerButton =
                createModernButton(
                        "REGISTER",
                        new Color(16, 185, 129));

        clearButton =
                createModernButton(
                        "CLEAR",
                        new Color(239, 68, 68));

        registerButton.addActionListener(this);

        clearButton.addActionListener(this);

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(1, 2, 15, 0));

        buttonPanel.setOpaque(false);

        buttonPanel.add(registerButton);

        buttonPanel.add(clearButton);

        formPanel.add(nameField);

        formPanel.add(emailField);

        formPanel.add(phoneField);

        formPanel.add(userField);

        formPanel.add(passField);

        formPanel.add(showPassword);

        formPanel.add(buttonPanel);

        registerCard.add(topPanel, BorderLayout.NORTH);

        registerCard.add(formPanel, BorderLayout.CENTER);

        // CENTER WRAPPER
        JPanel centerWrapper =
                new JPanel(
                        new GridBagLayout());

        centerWrapper.setOpaque(false);

        centerWrapper.add(registerCard);

        mainPanel.add(leftPanel, BorderLayout.WEST);

        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    // MODERN TEXT FIELD
    private JTextField createModernField(String hint) {

        JTextField field =
                new JTextField();

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        field.setForeground(Color.GRAY);

        field.setBackground(
                new Color(255, 255, 255, 30));

        field.setCaretColor(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(255, 255, 255, 60), 2),
                        new EmptyBorder(15, 20, 15, 20)));

        field.setText(hint);

        field.addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {

                if (field.getText().equals(hint)) {

                    field.setText("");

                    field.setForeground(Color.WHITE);
                }

                field.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        new Color(99, 102, 241), 2),
                                new EmptyBorder(15, 20, 15, 20)));
            }

            @Override
            public void focusLost(FocusEvent e) {

                if (field.getText().isEmpty()) {

                    field.setText(hint);

                    field.setForeground(Color.GRAY);
                }

                field.setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        new Color(255, 255, 255, 60), 2),
                                new EmptyBorder(15, 20, 15, 20)));
            }
        });

        return field;
    }

    // PASSWORD FIELD
    private JPasswordField createPasswordField(
            String hint) {

        JPasswordField field =
                new JPasswordField();

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        field.setForeground(Color.GRAY);

        field.setBackground(
                new Color(255, 255, 255, 30));

        field.setCaretColor(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(255, 255, 255, 60), 2),
                        new EmptyBorder(15, 20, 15, 20)));

        field.setText(hint);

        field.setEchoChar((char) 0);

        field.addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {

                if (String.valueOf(
                        field.getPassword()).equals(hint)) {

                    field.setText("");

                    field.setEchoChar('•');

                    field.setForeground(Color.WHITE);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {

                if (String.valueOf(
                        field.getPassword()).isEmpty()) {

                    field.setText(hint);

                    field.setEchoChar((char) 0);

                    field.setForeground(Color.GRAY);
                }
            }
        });

        return field;
    }

    // MODERN BUTTON
    private JButton createModernButton(
            String text,
            Color color) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 15));

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createEmptyBorder(
                        16,
                        20,
                        16,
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

        // REGISTER
        if (e.getSource() == registerButton) {

            String name =
                    nameField.getText();

            String email =
                    emailField.getText();

            String phone =
                    phoneField.getText();

            String username =
                    userField.getText();

            String password =
                    String.valueOf(
                            passField.getPassword());

            // VALIDATION
            if (name.isEmpty()
                    || email.isEmpty()
                    || phone.isEmpty()
                    || username.isEmpty()
                    || password.isEmpty()
                    || name.equals("Full Name")
                    || email.equals("Email Address")
                    || phone.equals("Phone Number")
                    || username.equals("Username")
                    || password.equals("Password")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Fields Cannot Be Empty");

                return;
            }

            try {

                Connection con =
                        DBConnection.getConnection();

                String query =
                        "INSERT INTO users(full_name,email,phone,username,password) VALUES(?,?,?,?,?)";

                PreparedStatement pst =
                        con.prepareStatement(query);

                pst.setString(1, name);

                pst.setString(2, email);

                pst.setString(3, phone);

                pst.setString(4, username);

                pst.setString(5, password);

                int rows =
                        pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Registration Successful");

                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Registration Failed");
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

            clearFields();
        }
    }

    // CLEAR FIELDS
    private void clearFields() {

        nameField.setText("Full Name");

        nameField.setForeground(Color.GRAY);

        emailField.setText("Email Address");

        emailField.setForeground(Color.GRAY);

        phoneField.setText("Phone Number");

        phoneField.setForeground(Color.GRAY);

        userField.setText("Username");

        userField.setForeground(Color.GRAY);

        passField.setText("Password");

        passField.setForeground(Color.GRAY);

        passField.setEchoChar((char) 0);
    }

    // GLASS CARD
    class GlassCard extends JPanel {

        private int radius;

        GlassCard(int radius) {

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

            g2.setColor(
                    new Color(20, 20, 35, 170));

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius);

            g2.setColor(
                    new Color(255, 255, 255, 50));

            g2.setStroke(
                    new BasicStroke(2f));

            g2.drawRoundRect(
                    1,
                    1,
                    getWidth() - 3,
                    getHeight() - 3,
                    radius,
                    radius);

            g2.dispose();

            super.paintComponent(g);
        }
    }

    // HEAVY GRAPHIC BACKGROUND
    class AnimatedBackground extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 =
                    (Graphics2D) g;

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            // MAIN GRADIENT
            GradientPaint gp =
                    new GradientPaint(
                            0,
                            0,
                            new Color(59, 130, 246),
                            getWidth(),
                            getHeight(),
                            new Color(139, 92, 246));

            g2.setPaint(gp);

            g2.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight());

            // BIG CIRCLES
            g2.setColor(
                    new Color(255, 255, 255, 30));

            g2.fillOval(-120, 40, 380, 380);

            g2.fillOval(1050, 500, 320, 320);

            g2.fillOval(500, -140, 280, 280);

            // GLOW RECTANGLES
            g2.setColor(
                    new Color(255, 255, 255, 12));

            for (int i = 0; i < 14; i++) {

                g2.fillRoundRect(
                        80 + (i * 90),
                        100 + (i * 18),
                        130,
                        130,
                        35,
                        35);
            }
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
                () -> new RegistrationFrame());
    }
}