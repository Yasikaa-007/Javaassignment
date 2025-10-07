package javaassignment;

public class Customer {
    private static int custCounter = 1;
    private int customerId;
    private String name;

    public Customer(String name) {
        this.name = name;
        this.customerId = custCounter++;
    }

    public String getName() {
        return name;
    }

    public int getCustomerId() {
        return customerId;
    }
}

