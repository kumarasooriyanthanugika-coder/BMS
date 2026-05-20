package service;

import datastructure.LinkedListADT;
import datastructure.QueueADT;
import datastructure.StackAD;
import datastructure.PriorityQueueADT;
import datastructure.TransactionPriorityQueue;

import filehandling.FileManager;

import model.Account;
import model.Transaction;
import model.CustomerTransaction;

import java.io.BufferedReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankService {

    private LinkedListADT accounts;
    private StackAD transactionHistory;
    private QueueADT transactionQueue;
    private PriorityQueueADT priorityQueue;
    private TransactionPriorityQueue customerQueue;

    public BankService() {

        accounts = new LinkedListADT();
        transactionHistory = new StackAD();
        transactionQueue = new QueueADT();
        priorityQueue = new PriorityQueueADT();
        customerQueue = new TransactionPriorityQueue();

        loadAccountsFromFile();
        loadPriorityRequestsFromFile();
        loadTransactionsFromFile();
    }

    public boolean createAccount(String accNo, String name, double balance, String type) {

        if (accounts.searchByAccountNumber(accNo) != null) {
            return false;
        }

        Account account = new Account(accNo, name, balance, type);
        accounts.addAccount(account);

        saveAccountsToFile();
        return true;
    }

    public boolean deposit(String accNo, double amount) {

        Account account = accounts.searchByAccountNumber(accNo);

        if (account == null || !account.isActive() || amount <= 0) {
            return false;
        }

        account.deposit(amount);

        Transaction transaction = new Transaction(
                generateTransactionId(),
                "Deposit",
                accNo,
                amount,
                getCurrentDate()
        );

        transactionHistory.push(transaction);
        transactionQueue.enqueue(transaction);

        saveAccountsToFile();
        saveTransactionsToFile();

        return true;
    }

    public boolean withdraw(String accNo, double amount) {

        Account account = accounts.searchByAccountNumber(accNo);

        if (account == null || !account.isActive() || amount <= 0) {
            return false;
        }

        boolean success = account.withdraw(amount);

        if (success) {

            Transaction transaction = new Transaction(
                    generateTransactionId(),
                    "Withdraw",
                    accNo,
                    amount,
                    getCurrentDate()
            );

            transactionHistory.push(transaction);
            transactionQueue.enqueue(transaction);

            saveAccountsToFile();
            saveTransactionsToFile();
        }

        return success;
    }

    public boolean transfer(String fromAcc, String toAcc, double amount) {

        Account sender = accounts.searchByAccountNumber(fromAcc);
        Account receiver = accounts.searchByAccountNumber(toAcc);

        if (sender == null || receiver == null || amount <= 0) {
            return false;
        }

        if (!sender.isActive() || !receiver.isActive()) {
            return false;
        }

        if (sender.withdraw(amount)) {

            receiver.deposit(amount);

            Transaction transaction = new Transaction(
                    generateTransactionId(),
                    "Transfer",
                    fromAcc + " to " + toAcc,
                    amount,
                    getCurrentDate()
            );

            transactionHistory.push(transaction);
            transactionQueue.enqueue(transaction);

            saveAccountsToFile();
            saveTransactionsToFile();

            return true;
        }

        return false;
    }

    public boolean updateAccount(String accNo, String newName, String newType) {

        boolean updated = accounts.updateAccount(accNo, newName, newType);

        if (updated) {
            saveAccountsToFile();
        }

        return updated;
    }

    public boolean closeAccount(String accNo) {

        boolean closed = accounts.closeAccount(accNo);

        if (closed) {
            saveAccountsToFile();
        }

        return closed;
    }

    public Account searchAccountByNumber(String accNo) {
        return accounts.searchByAccountNumber(accNo);
    }

    public Account searchAccountByName(String name) {
        return accounts.searchByCustomerName(name);
    }

    public String viewAllAccounts() {
        return accounts.displayAccounts();
    }

    public String viewTransactionHistory() {
        return transactionHistory.displayHistory();
    }

    public Transaction undoLastTransaction() {
        Transaction transaction = transactionHistory.pop();
        saveTransactionsToFile();
        return transaction;
    }

    public String viewTransactionQueue() {
        return transactionQueue.displayQueue();
    }

    public Transaction processNextTransaction() {
        return transactionQueue.dequeue();
    }

    public void addPriorityRequest(String customerName, String requestType, int priority) {

        priorityQueue.enqueue(customerName, requestType, priority);
        savePriorityRequestsToFile();
    }

    public String processPriorityRequest() {

        String result = priorityQueue.dequeue();
        savePriorityRequestsToFile();
        return result;
    }

    public String viewPriorityRequests() {
        return priorityQueue.displayPriorityQueue();
    }

    // New customer transaction priority queue methods

    public void addCustomerTransaction(String customerName,
                                       String transactionType,
                                       int priority) {

        CustomerTransaction transaction =
                new CustomerTransaction(
                        customerName,
                        transactionType,
                        priority
                );

        customerQueue.enqueue(transaction);
    }

    public String viewCustomerTransactions() {
        return customerQueue.displayQueue();
    }

    public CustomerTransaction processCustomerTransaction() {
        return customerQueue.dequeue();
    }

    public int getTotalAccounts() {

        String data = accounts.displayAccounts();

        if (data.equals("No accounts available.")) {
            return 0;
        }

        return data.split("\n").length;
    }

    public int getTotalTransactions() {

        String data = transactionHistory.displayHistory();

        if (data.equals("No transaction history available.")) {
            return 0;
        }

        return data.split("\n").length;
    }

    public int getPendingTransactions() {

        String data = transactionQueue.displayQueue();

        if (data.equals("No transactions in queue.")) {
            return 0;
        }

        return data.split("\n").length;
    }

    public int getPriorityRequestCount() {

        String data = priorityQueue.displayPriorityQueue();

        if (data.equals("No priority requests available.")) {
            return 0;
        }

        return data.split("\n").length;
    }

    private void saveAccountsToFile() {

        FileManager.clearFile();

        for (Account account : accounts.getAllAccounts()) {

            String line =
                    account.getAccountNumber() + "|"
                    + account.getCustomerName() + "|"
                    + account.getBalance() + "|"
                    + account.getAccountType() + "|"
                    + account.isActive();

            FileManager.saveLine(line);
        }
    }

    private void loadAccountsFromFile() {

        try {

            BufferedReader br = FileManager.readFile();

            if (br == null) {
                return;
            }

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 5) {

                    String accNo = data[0];
                    String name = data[1];
                    double balance = Double.parseDouble(data[2]);
                    String type = data[3];
                    boolean active = Boolean.parseBoolean(data[4]);

                    Account account = new Account(accNo, name, balance, type);

                    if (!active) {
                        account.closeAccount();
                    }

                    accounts.addAccount(account);
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Load Account Error: " + e.getMessage());
        }
    }

    private void savePriorityRequestsToFile() {

        FileManager.clearSpecificFile("priority.txt");

        for (String line : priorityQueue.getAllRequests()) {
            FileManager.saveLineToFile("priority.txt", line);
        }
    }

    private void loadPriorityRequestsFromFile() {

        try {

            BufferedReader br = FileManager.readSpecificFile("priority.txt");

            if (br == null) {
                return;
            }

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 3) {

                    String customerName = data[0];
                    String requestType = data[1];
                    int priority = Integer.parseInt(data[2]);

                    priorityQueue.enqueue(customerName, requestType, priority);
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Load Priority Error: " + e.getMessage());
        }
    }

    private void saveTransactionsToFile() {

        FileManager.clearSpecificFile("transactions.txt");

        String history = transactionHistory.displayHistory();

        if (!history.equals("No transaction history available.")) {

            String[] lines = history.split("\n");

            for (String line : lines) {
                FileManager.saveLineToFile("transactions.txt", line);
            }
        }
    }

    private void loadTransactionsFromFile() {

        try {

            BufferedReader br = FileManager.readSpecificFile("transactions.txt");

            if (br == null) {
                return;
            }

            String line;

            while ((line = br.readLine()) != null) {

                Transaction transaction = new Transaction(
                        "OLD",
                        "Loaded",
                        line,
                        0,
                        getCurrentDate()
                );

                transactionHistory.push(transaction);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Load Transaction Error: " + e.getMessage());
        }
    }

    private String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }

    private String getCurrentDate() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        return LocalDateTime.now().format(formatter);
    }
}