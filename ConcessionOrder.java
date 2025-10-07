package javaassignment;


import java.util.*;

public class ConcessionOrder {
    private static int orderCounter = 1;
    private int orderId;
    private Customer customer;
    private Booking booking; // Optional
    private Map<String, Integer> items;

    public ConcessionOrder(Customer customer, Booking booking) {
        this.customer = customer;
        this.booking = booking;
        this.orderId = orderCounter++;
        items = new HashMap<>();
    }

    public void addItem(String item, int qty) {
        items.put(item, items.getOrDefault(item, 0) + qty);
    }

    public double getTotal() {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            total += getItemPrice(entry.getKey()) * entry.getValue();
        }
        return total;
    }

    private double getItemPrice(String item) {
        switch (item.toLowerCase()) {
            case "popcorn": return 50;
            case "soda": return 30;
            case "nachos": return 70;
            default: return 40;
        }
    }

    public String getReceipt() {
        StringBuilder sb = new StringBuilder();
        sb.append("Concession Order ID: ").append(orderId).append("\nItems:\n");
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            sb.append(entry.getKey()).append(" x").append(entry.getValue())
              .append(" = ").append(getItemPrice(entry.getKey()) * entry.getValue()).append("\n");
        }
        sb.append("Total: ").append(getTotal()).append("\n");
        return sb.toString();
    }
}

