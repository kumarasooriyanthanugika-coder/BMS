package gui;

import model.Account;
import service.BankService;

import javax.swing.*;
import java.awt.*;

public class SearchFrame extends JFrame {

    private JTextField txtSearch;
    private JComboBox<String> cmbSearchType;
    private JTextArea txtResult;

    private JButton btnSearch;
    private JButton btnViewAll;
    private JButton btnClear;
    private JButton btnBack;

    private BankService bankService;

    public SearchFrame(BankService bankService) {
        this.bankService = bankService;

        setTitle("Banking Management System - Search Account");
        setSize(790, 570);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(232, 248, 245));

        JLabel lblTitle = new JLabel("Search & Inquiry");
        lblTitle.setBounds(270, 25, 280, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 30));
        lblTitle.setForeground(new Color(0, 105, 92));
        add(lblTitle);

        JPanel searchPanel = new JPanel();
        searchPanel.setBounds(70, 90, 650, 170);
        searchPanel.setLayout(null);
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 136), 3));
        add(searchPanel);

        JLabel lblSearchType = new JLabel("Search Type:");
        lblSearchType.setBounds(55, 35, 130, 30);
        lblSearchType.setFont(new Font("Arial", Font.BOLD, 15));
        searchPanel.add(lblSearchType);

        String[] searchTypes = {
                "Account Number",
                "Customer Name"
        };

        cmbSearchType = new JComboBox<>(searchTypes);
        cmbSearchType.setBounds(210, 35, 310, 30);
        searchPanel.add(cmbSearchType);

        JLabel lblSearch = new JLabel("Search Value:");
        lblSearch.setBounds(55, 90, 130, 30);
        lblSearch.setFont(new Font("Arial", Font.BOLD, 15));
        searchPanel.add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setBounds(210, 90, 310, 30);
        searchPanel.add(txtSearch);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(60, 290, 130, 40);
        btnSearch.setBackground(new Color(0, 150, 136));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnSearch);

        btnViewAll = new JButton("View All");
        btnViewAll.setBounds(210, 290, 130, 40);
        btnViewAll.setBackground(new Color(52, 152, 219));
        btnViewAll.setForeground(Color.WHITE);
        btnViewAll.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnViewAll);

        btnClear = new JButton("Clear");
        btnClear.setBounds(360, 290, 130, 40);
        btnClear.setBackground(new Color(155, 89, 182));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnClear);

        btnBack = new JButton("⬅ Back");
        btnBack.setBounds(510, 290, 150, 40);
        btnBack.setBackground(new Color(44, 62, 80));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 16));
        btnBack.setFocusPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 136), 3));
        add(btnBack);

        txtResult = new JTextArea();
        txtResult.setEditable(false);
        txtResult.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtResult.setBackground(new Color(255, 255, 245));
        txtResult.setForeground(new Color(35, 35, 35));

        JScrollPane scrollPane = new JScrollPane(txtResult);
        scrollPane.setBounds(70, 360, 650, 120);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 136), 2));
        add(scrollPane);

        btnSearch.addActionListener(e -> searchAccount());

        btnViewAll.addActionListener(e ->
                txtResult.setText(bankService.viewAllAccounts()));

        btnClear.addActionListener(e -> clearFields());

        btnBack.addActionListener(e -> {
            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);
            this.dispose();
        });
    }

    public SearchFrame() {
        this(new BankService());
    }

    private void searchAccount() {

        String searchValue = txtSearch.getText().trim();

        if (searchValue.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter search value!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String searchType = cmbSearchType.getSelectedItem().toString();
        Account account;

        if (searchType.equals("Account Number")) {
            account = bankService.searchAccountByNumber(searchValue);
        } else {
            account = bankService.searchAccountByName(searchValue);
        }

        if (account != null) {
            txtResult.setText("Account Found Successfully!\n\n" + account.toString());
        } else {
            txtResult.setText("Account Not Found!");
        }
    }

    private void clearFields() {
        txtSearch.setText("");
        cmbSearchType.setSelectedIndex(0);
        txtResult.setText("");
    }
}