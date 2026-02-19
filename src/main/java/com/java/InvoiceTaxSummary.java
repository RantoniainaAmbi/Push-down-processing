package com.java;

public class InvoiceTaxSummary {
    private int id;
    private double totalHt;
    private double totalTva;
    private double totalTtc;

    public InvoiceTaxSummary(int id, double totalHt, double totalTva, double totalTtc) {
        this.id = id;
        this.totalHt = totalHt;
        this.totalTva = totalTva;
        this.totalTtc = totalTtc;
    }

    @Override
    public String toString() {
        return id + " HT " + String.format("%.2f", totalHt) +
                " | TVA " + String.format("%.2f", totalTva) +
                " | TTC " + String.format("%.2f", totalTtc);
    }
}