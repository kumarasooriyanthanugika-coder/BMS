package model;

public class Transaction {

    private String transactionId;
    private String transactionType;
    private String accountNumber;
    private double amount;
    private String date;

    public Transaction(String transactionId, String transactionType,
                       String accountNumber, double amount, String date) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.date = date;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount > 0) {
            this.amount = amount;
        }
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
                ", Type: " + transactionType +
                ", Account Number: " + accountNumber +
                ", Amount: " + amount +
                ", Date: " + date;
    }
}
