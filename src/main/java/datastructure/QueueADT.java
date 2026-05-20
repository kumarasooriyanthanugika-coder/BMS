package datastructure;

import model.Transaction;

public class QueueADT {

    private Node front;
    private Node rear;

    private class Node {

        Transaction transaction;
        Node next;

        Node(Transaction transaction) {
            this.transaction = transaction;
            this.next = null;
        }
    }

    // Enqueue operation
    public void enqueue(Transaction transaction) {

        Node newNode = new Node(transaction);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Dequeue operation
    public Transaction dequeue() {

        if (isEmpty()) {
            return null;
        }

        Transaction transaction = front.transaction;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return transaction;
    }

    // View first transaction
    public Transaction peek() {

        if (isEmpty()) {
            return null;
        }

        return front.transaction;
    }

    // Check queue empty or not
    public boolean isEmpty() {
        return front == null;
    }

    // Display queue transactions
    public String displayQueue() {

        if (isEmpty()) {
            return "No transactions in queue.";
        }

        StringBuilder result = new StringBuilder();

        Node current = front;

        while (current != null) {
            result.append(current.transaction.toString()).append("\n");
            current = current.next;
        }

        return result.toString();
    }
}