package model;

public class CustomerTransaction {

    private String customerName;
    private String transactionType;
    private int priority;

    public CustomerTransaction(String customerName,
                               String transactionType,
                               int priority) {

        this.customerName = customerName;
        this.transactionType = transactionType;
        this.priority = priority;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {

        String level;

        if (priority == 3) {
            level = "VIP";
        }

        else if (priority == 2) {
            level = "Urgent";
        }

        else {
            level = "Normal";
        }

        return "Customer: " + customerName
                + " | Transaction: " + transactionType
                + " | Priority: " + level;
    }
}