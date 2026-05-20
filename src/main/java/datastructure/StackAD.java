package datastructure;

import model.Transaction;

public class StackAD {

    private Node top;

    private class Node {
        Transaction transaction;
        Node next;

        Node(Transaction transaction) {
            this.transaction = transaction;
            this.next = null;
        }
    }

    // Push transaction into stack
    public void push(Transaction transaction) {

        Node newNode = new Node(transaction);

        newNode.next = top;
        top = newNode;
    }

    // Pop transaction from stack
    public Transaction pop() {

        if (isEmpty()) {
            return null;
        }

        Transaction transaction = top.transaction;
        top = top.next;

        return transaction;
    }

    // View top transaction
    public Transaction peek() {

        if (isEmpty()) {
            return null;
        }

        return top.transaction;
    }

    // Check stack empty or not
    public boolean isEmpty() {
        return top == null;
    }

    // Display transaction history
    public String displayHistory() {

        if (isEmpty()) {
            return "No transaction history available.";
        }

        StringBuilder result = new StringBuilder();

        Node current = top;

        while (current != null) {
            result.append(current.transaction.toString()).append("\n");
            current = current.next;
        }

        return result.toString();
    }
}