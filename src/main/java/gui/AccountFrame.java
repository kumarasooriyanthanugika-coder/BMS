package gui;

import service.BankService;

import javax.swing.*;
import java.awt.*;
import model.Account;

public class AccountFrame extends JFrame {

    private JTextField txtAccountNumber;
    private JTextField txtCustomerName;
    private JTextField txtBalance;

    private JComboBox<String> cmbAccountType;

    private JTextArea txtDisplay;

    private JButton btnCreate;
    private JButton btnUpdate;
    private JButton btnCloseAccount;
    private JButton btnSearch;
    private JButton btnView;
    private JButton btnClear;
    private JButton btnBack;

    private BankService bankService;

    public AccountFrame(BankService bankService) {

        this.bankService = bankService;

        setTitle("Banking Management System - Account Management");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(230, 240, 255));

        JLabel lblTitle = new JLabel("Account Management");
        lblTitle.setBounds(270, 20, 350, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(new Color(20, 60, 120));
        add(lblTitle);

        JPanel inputPanel = new JPanel();
        inputPanel.setBounds(60, 90, 700, 220);
        inputPanel.setLayout(null);

        inputPanel.setBackground(Color.WHITE);

        inputPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(52, 152, 219), 3));

        add(inputPanel);

        JLabel lblAccNo = new JLabel("Account Number:");
        lblAccNo.setBounds(40, 30, 150, 30);
        lblAccNo.setFont(new Font("Arial", Font.BOLD, 15));
        inputPanel.add(lblAccNo);

        txtAccountNumber = new JTextField();
        txtAccountNumber.setBounds(220, 30, 250, 30);
        inputPanel.add(txtAccountNumber);

        JLabel lblCustomer = new JLabel("Customer Name:");
        lblCustomer.setBounds(40, 80, 150, 30);
        lblCustomer.setFont(new Font("Arial", Font.BOLD, 15));
        inputPanel.add(lblCustomer);

        txtCustomerName = new JTextField();
        txtCustomerName.setBounds(220, 80, 250, 30);
        inputPanel.add(txtCustomerName);

        JLabel lblBalance = new JLabel("Balance:");
        lblBalance.setBounds(40, 130, 150, 30);
        lblBalance.setFont(new Font("Arial", Font.BOLD, 15));
        inputPanel.add(lblBalance);

        txtBalance = new JTextField();
        txtBalance.setBounds(220, 130, 250, 30);
        inputPanel.add(txtBalance);

        JLabel lblType = new JLabel("Account Type:");
        lblType.setBounds(40, 180, 150, 30);
        lblType.setFont(new Font("Arial", Font.BOLD, 15));
        inputPanel.add(lblType);

        String[] types = {"Savings", "Current"};

        cmbAccountType = new JComboBox<>(types);
        cmbAccountType.setBounds(220, 180, 250, 30);
        inputPanel.add(cmbAccountType);

        btnCreate = new JButton("Create");
        btnCreate.setBounds(540, 30, 120, 35);
        btnCreate.setBackground(new Color(46, 204, 113));
        btnCreate.setForeground(Color.WHITE);
        btnCreate.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnCreate);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(540, 75, 120, 35);
        btnUpdate.setBackground(new Color(52, 152, 219));
        btnUpdate.setForeground(Color.WHITE);
        btnUpdate.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnUpdate);

        btnCloseAccount = new JButton("Close");
        btnCloseAccount.setBounds(540, 120, 120, 35);
        btnCloseAccount.setBackground(new Color(231, 76, 60));
        btnCloseAccount.setForeground(Color.WHITE);
        btnCloseAccount.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnCloseAccount);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(540, 165, 120, 35);
        btnSearch.setBackground(new Color(155, 89, 182));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnSearch);

        inputPanel.add(btnCreate);
        inputPanel.add(btnUpdate);
        inputPanel.add(btnCloseAccount);
        inputPanel.add(btnSearch);

        btnView = new JButton("View Accounts");
        btnView.setBounds(180, 340, 180, 40);
        btnView.setBackground(new Color(26, 188, 156));
        btnView.setForeground(Color.WHITE);
        btnView.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnView);

        btnClear = new JButton("Clear");
        btnClear.setBounds(390, 340, 120, 40);
        btnClear.setBackground(new Color(241, 196, 15));
        btnClear.setForeground(Color.BLACK);
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnClear);

        btnBack = new JButton("⬅ Back");
        btnBack.setBounds(540, 340, 140, 40);

        btnBack.setBackground(new Color(44, 62, 80));
        btnBack.setForeground(Color.WHITE);

        btnBack.setFont(new Font("Arial", Font.BOLD, 15));

        btnBack.setFocusPainted(false);

        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnBack.setBorder(
                BorderFactory.createLineBorder(
                        new Color(52, 152, 219), 3));

        add(btnBack);

        txtDisplay = new JTextArea();
        txtDisplay.setEditable(false);

        txtDisplay.setFont(new Font("Consolas", Font.PLAIN, 14));

        txtDisplay.setBackground(new Color(255, 255, 245));

        JScrollPane scrollPane = new JScrollPane(txtDisplay);

        scrollPane.setBounds(60, 410, 700, 140);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(52, 152, 219), 2));

        add(scrollPane);

        btnCreate.addActionListener(e -> createAccount());

        btnUpdate.addActionListener(e -> updateAccount());

        btnCloseAccount.addActionListener(e -> closeAccount());

        btnSearch.addActionListener(e -> searchAccount());

        btnView.addActionListener(e ->
                txtDisplay.setText(bankService.viewAllAccounts()));

        btnClear.addActionListener(e -> clearFields());

        btnBack.addActionListener(e -> {

            DashboardFrame dashboard =
                    new DashboardFrame(bankService);

            dashboard.setVisible(true);

            this.dispose();
        });
    }

    public AccountFrame() {
        this(new BankService());
    }

    private void createAccount() {

        try {

            String accNo = txtAccountNumber.getText();
            String name = txtCustomerName.getText();

            double balance =
                    Double.parseDouble(txtBalance.getText());

            String type =
                    cmbAccountType.getSelectedItem().toString();

            boolean created =
                    bankService.createAccount(
                            accNo, name, balance, type);

            if (created) {

                JOptionPane.showMessageDialog(this,
                        "Account Created Successfully!");

                txtDisplay.setText(bankService.viewAllAccounts());

                clearFields();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Account Number Already Exists!");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");
        }
    }

   private void updateAccount() {

    try {

        String accNo =
                txtAccountNumber.getText().trim();

        String newName =
                txtCustomerName.getText().trim();

        double newBalance =
                Double.parseDouble(
                        txtBalance.getText().trim());

        String newType =
                cmbAccountType
                        .getSelectedItem()
                        .toString();

        if (accNo.isEmpty() || newName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields!"
            );

            return;
        }

        Account account =
                bankService.searchAccountByNumber(accNo);

        if (account != null) {

            // UPDATE VALUES

            account.setCustomerName(newName);

            account.setBalance(newBalance);

            account.setAccountType(newType);

            JOptionPane.showMessageDialog(
                    this,
                    "Account Updated Successfully!"
            );

            txtDisplay.setText(
                    bankService.viewAllAccounts());

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Account Not Found!"
            );
        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
                this,
                "Update Failed!"
        );
    }
}
    private void closeAccount() {

        String accNo = txtAccountNumber.getText();

        boolean closed =
                bankService.closeAccount(accNo);

        if (closed) {

            JOptionPane.showMessageDialog(this,
                    "Account Closed Successfully!");

            txtDisplay.setText(bankService.viewAllAccounts());

        } else {

            JOptionPane.showMessageDialog(this,
                    "Account Not Found!");
        }
    }

   private void searchAccount() {

    String accNo =
            txtAccountNumber.getText().trim();

    if (accNo.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter account number!"
        );

        return;
    }

    var account =
            bankService.searchAccountByNumber(accNo);

    if (account != null) {

        // LOAD DATA INTO FIELDS

        txtCustomerName.setText(
                account.getCustomerName());

        txtBalance.setText(
                String.valueOf(account.getBalance()));

        cmbAccountType.setSelectedItem(
                account.getAccountType());

        txtDisplay.setText(
                "Account Found!\n\n"
                + account.toString());

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Account Not Found!"
        );
    }
}

    private void clearFields() {

        txtAccountNumber.setText("");
        txtCustomerName.setText("");
        txtBalance.setText("");

        cmbAccountType.setSelectedIndex(0);
    }
}