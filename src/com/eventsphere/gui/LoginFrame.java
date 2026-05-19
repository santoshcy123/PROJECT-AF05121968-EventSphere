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

public class LoginFrame extends JFrame implements ActionListener {

    private JTextField userField;

    private JPasswordField passField;

    private JButton loginButton,
            clearButton,
            registerButton,
            forgotButton;

    private JCheckBox showPassword;

    public LoginFrame() {

        setTitle("EventSphere Login");

        setSize(1450, 820);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setUndecorated(false);

        // MAIN PANEL
        AnimatedGradientPanel mainPanel =
                new AnimatedGradientPanel();

        mainPanel.setLayout(new BorderLayout());

        // LEFT GRAPHIC PANEL
        JPanel leftPanel = new JPanel();

        leftPanel.setOpaque(false);

        leftPanel.setPreferredSize(
                new Dimension(650, 820));

        leftPanel.setLayout(
                new GridBagLayout());

        JPanel brandingBox = new JPanel();

        brandingBox.setOpaque(false);

        brandingBox.setLayout(
                new BoxLayout(
                        brandingBox,
                        BoxLayout.Y_AXIS));

        JLabel logo =
                new JLabel(
                        "<html><center>EVENT<br>SPHERE</center></html>");

        logo.setForeground(Color.WHITE);

        logo.setFont(
                new Font("Segoe UI", Font.BOLD, 72));

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle =
                new JLabel(
                        "Ultimate Smart Event Management Platform");

        subtitle.setForeground(
                new Color(230, 230, 230));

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

        brandingBox.add(logo);

        brandingBox.add(Box.createVerticalStrut(25));

        brandingBox.add(subtitle);

        brandingBox.add(Box.createVerticalStrut(15));

        brandingBox.add(miniText);

        leftPanel.add(brandingBox);

        // RIGHT LOGIN CARD
        GlassPanel loginCard =
                new GlassPanel(40);

        loginCard.setPreferredSize(
                new Dimension(520, 620));

        loginCard.setLayout(
                new BorderLayout());

        // TOP SECTION
        JPanel topPanel = new JPanel();

        topPanel.setOpaque(false);

        topPanel.setBorder(
                new EmptyBorder(40, 45, 20, 45));

        topPanel.setLayout(
                new BoxLayout(
                        topPanel,
                        BoxLayout.Y_AXIS));

        JLabel title =
                new JLabel("Welcome Back");

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 38));

        title.setForeground(Color.WHITE);

        JLabel desc =
                new JLabel(
                        "Login to continue into EventSphere");

        desc.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        desc.setForeground(
                new Color(210, 210, 210));

        topPanel.add(title);

        topPanel.add(Box.createVerticalStrut(12));

        topPanel.add(desc);

        // FORM PANEL
        JPanel formPanel = new JPanel();

        formPanel.setOpaque(false);

        formPanel.setBorder(
                new EmptyBorder(10, 45, 10, 45));

        formPanel.setLayout(
                new GridLayout(5, 1, 0, 22));

        userField =
                createModernField("Username");

        passField =
                createModernPasswordField("Password");

        showPassword =
                new JCheckBox("Show Password");

        showPassword.setForeground(Color.WHITE);

        showPassword.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        showPassword.setOpaque(false);

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {

                passField.setEchoChar((char) 0);

            } else {

                passField.setEchoChar('•');
            }
        });

        loginButton =
                createModernButton(
                        "LOGIN",
                        new Color(99, 102, 241));

        clearButton =
                createModernButton(
                        "CLEAR",
                        new Color(239, 68, 68));

        registerButton =
                createModernButton(
                        "REGISTER",
                        new Color(16, 185, 129));

        forgotButton =
                new JButton("Forgot Password?");

        forgotButton.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        forgotButton.setForeground(
                new Color(165, 180, 252));

        forgotButton.setBorderPainted(false);

        forgotButton.setContentAreaFilled(false);

        forgotButton.setFocusPainted(false);

        forgotButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        forgotButton.addActionListener(this);

        JPanel buttonPanel =
                new JPanel(
                        new GridLayout(1, 3, 15, 0));

        buttonPanel.setOpaque(false);

        buttonPanel.add(loginButton);

        buttonPanel.add(clearButton);

        buttonPanel.add(registerButton);

        formPanel.add(userField);

        formPanel.add(passField);

        formPanel.add(showPassword);

        formPanel.add(buttonPanel);

        formPanel.add(forgotButton);

        // CENTER WRAPPER
        JPanel centerWrapper =
                new JPanel(
                        new GridBagLayout());

        centerWrapper.setOpaque(false);

        loginCard.add(topPanel, BorderLayout.NORTH);

        loginCard.add(formPanel, BorderLayout.CENTER);

        centerWrapper.add(loginCard);

        // ADD MAIN COMPONENTS
        mainPanel.add(leftPanel, BorderLayout.WEST);

        mainPanel.add(centerWrapper, BorderLayout.CENTER);

        add(mainPanel);

        // ACTIONS
        loginButton.addActionListener(this);

        clearButton.addActionListener(this);

        registerButton.addActionListener(this);

        userField.addActionListener(
                e -> loginButton.doClick());

        passField.addActionListener(
                e -> loginButton.doClick());

        setVisible(true);
    }

    // MODERN FIELD
    private JTextField createModernField(String hint) {

        JTextField field = new JTextField();

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        field.setPreferredSize(
                new Dimension(350, 60));

        field.setForeground(Color.GRAY);

        field.setBackground(
                new Color(255, 255, 255, 30));

        field.setCaretColor(Color.WHITE);

        field.setBorder(BorderFactory.createCompoundBorder(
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
    private JPasswordField createModernPasswordField(
            String hint) {

        JPasswordField field =
                new JPasswordField();

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        field.setPreferredSize(
                new Dimension(350, 60));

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

                if (String.valueOf(field.getPassword())
                        .equals(hint)) {

                    field.setText("");

                    field.setEchoChar('•');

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

                if (String.valueOf(field.getPassword())
                        .isEmpty()) {

                    field.setText(hint);

                    field.setEchoChar((char) 0);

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
                        15,
                        20,
                        15,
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

    // LOGIN ACTIONS
    @Override
    public void actionPerformed(ActionEvent e) {

        // LOGIN
        if (e.getSource() == loginButton) {

            String username =
                    userField.getText();

            String password =
                    String.valueOf(
                            passField.getPassword());

            if (username.isEmpty()
                    || password.isEmpty()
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

                // ADMIN LOGIN
                String adminQuery =
                        "SELECT * FROM admin WHERE username=? AND password=?";

                PreparedStatement adminPst =
                        con.prepareStatement(adminQuery);

                adminPst.setString(1, username);

                adminPst.setString(2, password);

                ResultSet adminRs =
                        adminPst.executeQuery();

                if (adminRs.next()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Admin Login Successful");

                    new AdminDashboard();

                    dispose();

                    return;
                }

                // USER LOGIN
                String userQuery =
                        "SELECT * FROM users WHERE username=? AND password=?";

                PreparedStatement userPst =
                        con.prepareStatement(userQuery);

                userPst.setString(1, username);

                userPst.setString(2, password);

                ResultSet userRs =
                        userPst.executeQuery();

                if (userRs.next()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "User Login Successful");

                    new UserDashboard();

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid Username or Password");
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        }

        // CLEAR
        if (e.getSource() == clearButton) {

            userField.setText("Username");

            userField.setForeground(Color.GRAY);

            passField.setText("Password");

            passField.setForeground(Color.GRAY);

            passField.setEchoChar((char) 0);
        }

        // REGISTER
        if (e.getSource() == registerButton) {

            new RegistrationFrame();
        }

        // FORGOT PASSWORD
        if (e.getSource() == forgotButton) {

            String username =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Username");

            if (username == null
                    || username.isEmpty()) {

                return;
            }

            try {

                Connection con =
                        DBConnection.getConnection();

                String query =
                        "SELECT password FROM users WHERE username=?";

                PreparedStatement pst =
                        con.prepareStatement(query);

                pst.setString(1, username);

                ResultSet rs =
                        pst.executeQuery();

                if (rs.next()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Your Password is: "
                                    + rs.getString("password"));

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Username Not Found");
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }
        }
    }

    // GLASS PANEL
    class GlassPanel extends JPanel {

        private int radius;

        GlassPanel(int radius) {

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

            // GLASS EFFECT
            g2.setColor(
                    new Color(20, 20, 35, 170));

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius);

            // BORDER GLOW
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
    class AnimatedGradientPanel extends JPanel {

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

            // GRAPHIC CIRCLES
            g2.setColor(
                    new Color(255, 255, 255, 30));

            g2.fillOval(-100, 50, 350, 350);

            g2.fillOval(950, 500, 300, 300);

            g2.fillOval(500, -120, 250, 250);

            // GLOW EFFECTS
            g2.setColor(
                    new Color(255, 255, 255, 15));

            for (int i = 0; i < 12; i++) {

                g2.fillRoundRect(
                        100 + (i * 80),
                        100 + (i * 20),
                        120,
                        120,
                        30,
                        30);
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
                () -> new LoginFrame());
    }
}