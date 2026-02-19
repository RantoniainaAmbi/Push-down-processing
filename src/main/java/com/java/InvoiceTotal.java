package com.java;

public class InvoiceTotal {
    private int id;
    private String customerName;
    private InvoiceStatus status;
    private double total;

    public InvoiceTotal(int id, String customerName, InvoiceStatus status, double total) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.total = total;
    }

    @Override
    public String toString() {
        return id + " | " + customerName + " | " + status + " | " + String.format("%.2f", total);
    }
}