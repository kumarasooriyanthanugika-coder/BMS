package datastructure;

import model.CustomerTransaction;

public class TransactionPriorityQueue {

    private Node front;

    private class Node {

        CustomerTransaction transaction;
        Node next;

        Node(CustomerTransaction transaction) {
            this.transaction = transaction;
        }
    }

    public void enqueue(CustomerTransaction transaction) {

        Node newNode = new Node(transaction);

        if (front == null ||
                transaction.getPriority()
                > front.transaction.getPriority()) {

            newNode.next = front;
            front = newNode;

        } else {

            Node current = front;

            while (current.next != null &&
                    current.next.transaction.getPriority()
                    >= transaction.getPriority()) {

                current = current.next;
            }

            newNode.next = current.next;
            current.next = newNode;
        }
    }

    public CustomerTransaction dequeue() {

        if (front == null) {
            return null;
        }

        CustomerTransaction temp =
                front.transaction;

        front = front.next;

        return temp;
    }

    public String displayQueue() {

        if (front == null) {
            return "No Transactions Available";
        }

        StringBuilder sb = new StringBuilder();

        Node current = front;

        while (current != null) {

            sb.append(current.transaction.toString())
                    .append("\n");

            current = current.next;
        }

        return sb.toString();
    }
}