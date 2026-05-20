package datastructure;

import model.Account;
import java.util.ArrayList;

public class LinkedListADT {

    private Node head;

    private class Node {
        Account account;
        Node next;

        Node(Account account) {
            this.account = account;
            this.next = null;
        }
    }

    public void addAccount(Account account) {
        Node newNode = new Node(account);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }
    }

    public Account searchByAccountNumber(String accountNumber) {
        Node current = head;

        while (current != null) {
            if (current.account.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return current.account;
            }
            current = current.next;
        }

        return null;
    }

    public Account searchByCustomerName(String customerName) {
        Node current = head;

        while (current != null) {
            if (current.account.getCustomerName().equalsIgnoreCase(customerName)) {
                return current.account;
            }
            current = current.next;
        }

        return null;
    }

    public boolean updateAccount(String accountNumber, String newName, String newType) {
        Account account = searchByAccountNumber(accountNumber);

        if (account != null && account.isActive()) {
            account.setCustomerName(newName);
            account.setAccountType(newType);
            return true;
        }

        return false;
    }

    public boolean closeAccount(String accountNumber) {
        Account account = searchByAccountNumber(accountNumber);

        if (account != null && account.isActive()) {
            account.closeAccount();
            return true;
        }

        return false;
    }

    public String displayAccounts() {
        if (head == null) {
            return "No accounts available.";
        }

        StringBuilder result = new StringBuilder();
        Node current = head;

        while (current != null) {
            result.append(current.account.toString()).append("\n");
            current = current.next;
        }

        return result.toString();
    }

    public ArrayList<Account> getAllAccounts() {
        ArrayList<Account> list = new ArrayList<>();

        Node current = head;

        while (current != null) {
            list.add(current.account);
            current = current.next;
        }

        return list;
    }

    public boolean isEmpty() {
        return head == null;
    }
}