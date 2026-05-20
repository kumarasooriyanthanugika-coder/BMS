package gui;

import service.BankService;

import javax.swing.*;
import java.awt.*;

public class PriorityServiceFrame extends JFrame {

    private JTextField txtCustomerName;

    private JComboBox<String> cmbRequestType;
    private JComboBox<String> cmbPriority;

    private JTextArea txtDisplay;

    private JButton btnAddRequest;
    private JButton btnProcessRequest;
    private JButton btnViewRequests;
    private JButton btnClear;
    private JButton btnBack;

    private BankService bankService;

    public PriorityServiceFrame(BankService bankService) {

        this.bankService = bankService;

        setTitle("Banking Management System - Priority Services");
        setSize(790, 590);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(new Color(255, 245, 230));

        JLabel lblTitle =
                new JLabel("VIP & Urgent Priority Services");

        lblTitle.setBounds(185, 20, 450, 40);

        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));

        lblTitle.setForeground(new Color(160, 90, 20));

        add(lblTitle);

        JPanel inputPanel = new JPanel();

        inputPanel.setBounds(60, 85, 650, 210);

        inputPanel.setLayout(null);

        inputPanel.setBackground(Color.WHITE);

        inputPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 140, 40), 3));

        add(inputPanel);

        JLabel lblCustomerName =
                new JLabel("Customer Name:");

        lblCustomerName.setBounds(45, 35, 150, 30);

        lblCustomerName.setFont(
                new Font("Arial", Font.BOLD, 15));

        inputPanel.add(lblCustomerName);

        txtCustomerName = new JTextField();

        txtCustomerName.setBounds(220, 35, 310, 30);

        inputPanel.add(txtCustomerName);

        JLabel lblRequestType =
                new JLabel("Request Type:");

        lblRequestType.setBounds(45, 85, 150, 30);

        lblRequestType.setFont(
                new Font("Arial", Font.BOLD, 15));

        inputPanel.add(lblRequestType);

        String[] requestTypes = {
                "Account Opening",
                "Loan Inquiry",
                "Card Issue",
                "Fund Transfer Issue",
                "Complaint Handling",
                "Other"
        };

        cmbRequestType =
                new JComboBox<>(requestTypes);

        cmbRequestType.setBounds(220, 85, 310, 30);

        inputPanel.add(cmbRequestType);

        JLabel lblPriority =
                new JLabel("Priority Level:");

        lblPriority.setBounds(45, 135, 150, 30);

        lblPriority.setFont(
                new Font("Arial", Font.BOLD, 15));

        inputPanel.add(lblPriority);

        String[] priorities = {
                "3 - VIP Customer",
                "2 - Urgent Request",
                "1 - Normal Request"
        };

        cmbPriority = new JComboBox<>(priorities);

        cmbPriority.setBounds(220, 135, 310, 30);

        inputPanel.add(cmbPriority);

        btnAddRequest = new JButton("Add Request");

        btnAddRequest.setBounds(45, 320, 140, 40);

        btnAddRequest.setBackground(
                new Color(46, 204, 113));

        btnAddRequest.setForeground(Color.WHITE);

        btnAddRequest.setFont(
                new Font("Arial", Font.BOLD, 14));

        add(btnAddRequest);

        btnProcessRequest = new JButton("Process");

        btnProcessRequest.setBounds(200, 320, 120, 40);

        btnProcessRequest.setBackground(
                new Color(231, 76, 60));

        btnProcessRequest.setForeground(Color.WHITE);

        btnProcessRequest.setFont(
                new Font("Arial", Font.BOLD, 14));

        add(btnProcessRequest);

        btnViewRequests = new JButton("View Requests");

        btnViewRequests.setBounds(335, 320, 140, 40);

        btnViewRequests.setBackground(
                new Color(52, 152, 219));

        btnViewRequests.setForeground(Color.WHITE);

        btnViewRequests.setFont(
                new Font("Arial", Font.BOLD, 14));

        add(btnViewRequests);

        btnClear = new JButton("Clear");

        btnClear.setBounds(490, 320, 90, 40);

        btnClear.setBackground(
                new Color(155, 89, 182));

        btnClear.setForeground(Color.WHITE);

        btnClear.setFont(
                new Font("Arial", Font.BOLD, 14));

        add(btnClear);

        btnBack = new JButton("⬅ Back");

        btnBack.setBounds(595, 320, 120, 40);

        btnBack.setBackground(
                new Color(44, 62, 80));

        btnBack.setForeground(Color.WHITE);

        btnBack.setFont(
                new Font("Arial", Font.BOLD, 15));

        btnBack.setFocusPainted(false);

        btnBack.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        btnBack.setBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 140, 40), 3));

        add(btnBack);

        txtDisplay = new JTextArea();

        txtDisplay.setEditable(false);

        txtDisplay.setFont(
                new Font("Consolas", Font.PLAIN, 14));

        txtDisplay.setBackground(
                new Color(255, 255, 245));

        txtDisplay.setForeground(
                new Color(50, 50, 50));

        JScrollPane scrollPane =
                new JScrollPane(txtDisplay);

        scrollPane.setBounds(60, 390, 650, 120);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(230, 140, 40), 2));

        add(scrollPane);

        // ADD REQUEST

        btnAddRequest.addActionListener(e -> {

            String customerName =
                    txtCustomerName.getText().trim();

            String requestType =
                    cmbRequestType.getSelectedItem().toString();

            int priority = getSelectedPriority();

            if (customerName.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter customer name!");

                return;
            }

            bankService.addPriorityRequest(
                    customerName,
                    requestType,
                    priority
            );

            txtDisplay.setText(
                    "Priority Request Added Successfully!\n\n"
                    + bankService.viewPriorityRequests());

            clearInputOnly();
        });

        // PROCESS REQUEST

        btnProcessRequest.addActionListener(e -> {

            String result =
                    bankService.processPriorityRequest();

            txtDisplay.setText(
                    "Processed Request:\n\n"
                    + result
                    + "\n\nRemaining Requests:\n"
                    + bankService.viewPriorityRequests());
        });

        // VIEW REQUESTS

        btnViewRequests.addActionListener(e -> {

            txtDisplay.setText(
                    bankService.viewPriorityRequests());
        });

        // CLEAR

        btnClear.addActionListener(e -> {

            txtDisplay.setText("");

            clearInputOnly();
        });

        // BACK

        btnBack.addActionListener(e -> {

            DashboardFrame dashboard =
                    new DashboardFrame(bankService);

            dashboard.setVisible(true);

            this.dispose();
        });
    }

    // DEFAULT CONSTRUCTOR

    public PriorityServiceFrame() {

        this(new BankService());
    }

    private int getSelectedPriority() {

        String selected =
                cmbPriority.getSelectedItem().toString();

        if (selected.startsWith("3")) {
            return 3;
        }

        else if (selected.startsWith("2")) {
            return 2;
        }

        else {
            return 1;
        }
    }

    private void clearInputOnly() {

        txtCustomerName.setText("");

        cmbRequestType.setSelectedIndex(0);

        cmbPriority.setSelectedIndex(0);
    }
}