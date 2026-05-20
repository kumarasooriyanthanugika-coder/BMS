package datastructure;

import java.util.ArrayList;

public class PriorityQueueADT {

    private Node front;

    private class Node {

        String customerName;
        String requestType;
        int priority;
        Node next;

        Node(String customerName, String requestType, int priority) {
            this.customerName = customerName;
            this.requestType = requestType;
            this.priority = priority;
            this.next = null;
        }
    }

    // Add VIP / urgent request
    public void enqueue(String customerName, String requestType, int priority) {

        Node newNode = new Node(customerName, requestType, priority);

        if (front == null || priority > front.priority) {

            newNode.next = front;
            front = newNode;

        } else {

            Node current = front;

            while (current.next != null &&
                    current.next.priority >= priority) {

                current = current.next;
            }

            newNode.next = current.next;
            current.next = newNode;
        }
    }

    // Process highest priority request
    public String dequeue() {

        if (isEmpty()) {
            return "No priority requests available.";
        }

        String result =
                "Customer Name: " + front.customerName +
                ", Request Type: " + front.requestType +
                ", Priority Level: " + front.priority;

        front = front.next;

        return result;
    }

    // View highest priority request
    public String peek() {

        if (isEmpty()) {
            return "No priority requests available.";
        }

        return "Customer Name: " + front.customerName +
                ", Request Type: " + front.requestType +
                ", Priority Level: " + front.priority;
    }

    // Check queue empty or not
    public boolean isEmpty() {
        return front == null;
    }

    // Display all priority requests
    public String displayPriorityQueue() {

        if (isEmpty()) {
            return "No priority requests available.";
        }

        StringBuilder result = new StringBuilder();

        Node current = front;

        while (current != null) {

            result.append("Customer Name: ")
                    .append(current.customerName)
                    .append(", Request Type: ")
                    .append(current.requestType)
                    .append(", Priority Level: ")
                    .append(current.priority)
                    .append("\n");

            current = current.next;
        }

        return result.toString();
    }

    // Get all priority requests for file saving
    public ArrayList<String> getAllRequests() {

        ArrayList<String> list = new ArrayList<>();

        Node current = front;

        while (current != null) {

            String line = current.customerName + "|"
                        + current.requestType + "|"
                        + current.priority;

            list.add(line);

            current = current.next;
        }

        return list;
    }
}