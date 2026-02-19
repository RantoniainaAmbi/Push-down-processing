package com.java;

public class InvoiceStatusTotal {
    private double totalPaid;
    private double totalConfirmed;
    private double totalDraft;

    public InvoiceStatusTotal(double totalPaid, double totalConfirmed, double totalDraft) {
        this.totalPaid = totalPaid;
        this.totalConfirmed = totalConfirmed;
        this.totalDraft = totalDraft;
    }

    public void display() {
        System.out.println("total_paid = " + String.format("%.2f", totalPaid));
        System.out.println("total_confirmed = " + String.format("%.2f", totalConfirmed));
        System.out.println("total_draft = " + String.format("%.2f", totalDraft));
    }
}