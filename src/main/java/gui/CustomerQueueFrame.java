package gui;

import service.BankService;

import javax.swing.*;
import java.awt.*;

public class CustomerQueueFrame extends JFrame {

    private JTextField txtCustomer;
    private JComboBox<String> cmbPriority;
    private JTextArea txtCustomers;

    private JButton btnAddCustomer;
    private JButton btnViewCustomers;
    private JButton btnProcessSelected;
    private JButton btnBack;

    private BankService bankService;

    private static int customerCounter = 1;

    public CustomerQueueFrame(BankService bankService) {

        this.bankService = bankService;

        setTitle("Customer Queue Management");
        setSize(820, 610);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel lblTitle = new JLabel("Customer Queue System");
        lblTitle.setBounds(220, 20, 420, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitle.setForeground(new Color(25, 70, 140));
        add(lblTitle);

        JPanel panel = new JPanel();
        panel.setBounds(80, 90, 640, 180);
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 3));
        add(panel);

        JLabel lblCustomer = new JLabel("Customer Token:");
        lblCustomer.setBounds(50, 40, 150, 30);
        lblCustomer.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblCustomer);

        txtCustomer = new JTextField();
        txtCustomer.setBounds(230, 40, 280, 30);
        txtCustomer.setEditable(false);
        txtCustomer.setText("Customer" + customerCounter);
        panel.add(txtCustomer);

        JLabel lblPriority = new JLabel("Customer Type:");
        lblPriority.setBounds(50, 95, 150, 30);
        lblPriority.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblPriority);

        String[] priorities = {
                "VIP",
                "Normal"
        };

        cmbPriority = new JComboBox<>(priorities);
        cmbPriority.setBounds(230, 95, 280, 30);
        panel.add(cmbPriority);

        btnAddCustomer = new JButton("Add Customer");
        btnAddCustomer.setBounds(50, 305, 160, 42);
        btnAddCustomer.setBackground(new Color(46, 204, 113));
        btnAddCustomer.setForeground(Color.WHITE);
        btnAddCustomer.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnAddCustomer);

        btnViewCustomers = new JButton("View Details");
        btnViewCustomers.setBounds(230, 305, 160, 42);
        btnViewCustomers.setBackground(new Color(52, 152, 219));
        btnViewCustomers.setForeground(Color.WHITE);
        btnViewCustomers.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnViewCustomers);

        btnProcessSelected = new JButton("Process Selected");
        btnProcessSelected.setBounds(410, 305, 180, 42);
        btnProcessSelected.setBackground(new Color(230, 126, 34));
        btnProcessSelected.setForeground(Color.WHITE);
        btnProcessSelected.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnProcessSelected);

        btnBack = new JButton("⬅ Back");
        btnBack.setBounds(610, 305, 130, 42);
        btnBack.setBackground(new Color(44, 62, 80));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnBack);

        txtCustomers = new JTextArea();
        txtCustomers.setEditable(false);
        txtCustomers.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtCustomers.setBackground(new Color(255, 255, 240));
        txtCustomers.setForeground(new Color(40, 40, 40));

        JScrollPane scrollPane = new JScrollPane(txtCustomers);
        scrollPane.setBounds(80, 380, 640, 130);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 2));
        add(scrollPane);

        btnAddCustomer.addActionListener(e -> addCustomer());

        btnViewCustomers.addActionListener(e ->
                txtCustomers.setText(bankService.viewCustomerTransactions()));

        btnProcessSelected.addActionListener(e -> processSelectedCustomer());

        btnBack.addActionListener(e -> {
            DashboardFrame dashboard = new DashboardFrame(bankService);
            dashboard.setVisible(true);
            this.dispose();
        });
    }

    public CustomerQueueFrame() {
        this(new BankService());
    }

    private void addCustomer() {

        String customerName = txtCustomer.getText();
        String customerType = cmbPriority.getSelectedItem().toString();
        int priority = getPriorityValue();

        bankService.addCustomerTransaction(customerName, customerType, priority);

        txtCustomers.setText(bankService.viewCustomerTransactions());

        JOptionPane.showMessageDialog(this,
                customerName + " added as " + customerType);

        customerCounter++;
        txtCustomer.setText("Customer" + customerCounter);
        cmbPriority.setSelectedIndex(0);
    }

    private void processSelectedCustomer() {

        String selectedText = txtCustomers.getSelectedText();

        if (selectedText == null || selectedText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select customer line from View Details!");
            return;
        }

        TransactionFrame transactionFrame =
                new TransactionFrame(bankService, selectedText);

        transactionFrame.setVisible(true);
        this.dispose();
    }

    private int getPriorityValue() {

        String priority = cmbPriority.getSelectedItem().toString();

        if (priority.equals("VIP")) {
            return 3;
        } else if (priority.equals("Normal")) {
            return 2;
        } else {
            return 1;
        }
    }
}