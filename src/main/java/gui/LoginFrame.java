package gui;

import javax.swing.*;
import java.awt.*;
import service.BankService;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnClear;

    public LoginFrame() {

        setTitle("Banking Management System - Login");
        setSize(560, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(225, 240, 255));

        JLabel lblTitle = new JLabel("Banking Management System");
        lblTitle.setBounds(95, 25, 400, 35);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(new Color(20, 70, 140));
        add(lblTitle);

        JLabel lblSubTitle = new JLabel("Bank Staff Login");
        lblSubTitle.setBounds(205, 60, 200, 25);
        lblSubTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblSubTitle.setForeground(new Color(44, 62, 80));
        add(lblSubTitle);

        JPanel panel = new JPanel();
        panel.setBounds(80, 105, 390, 210);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(30, 100, 180), 3));
        add(panel);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(45, 35, 100, 30);
        lblUsername.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(155, 35, 180, 30);
        panel.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(45, 85, 100, 30);
        lblPassword.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(155, 85, 180, 30);
        panel.add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(70, 145, 110, 35);
        btnLogin.setBackground(new Color(46, 134, 222));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btnLogin);

        btnClear = new JButton("Clear");
        btnClear.setBounds(205, 145, 110, 35);
        btnClear.setBackground(new Color(155, 89, 182));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.setFocusPainted(false);
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btnClear);

       

        btnLogin.addActionListener(e -> login());
        btnClear.addActionListener(e -> clearFields());
    }

    private void login() {

        String username = txtUsername.getText().trim();
        String password = String.valueOf(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (username.equals("Thanugi") && password.equals("Thanugi2109")) {

            JOptionPane.showMessageDialog(this, "Login Successful!");

            BankService bankService = new BankService();

            DashboardFrame dashboard = new DashboardFrame(bankService);
            dashboard.setVisible(true);

            this.dispose();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtUsername.requestFocus();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}