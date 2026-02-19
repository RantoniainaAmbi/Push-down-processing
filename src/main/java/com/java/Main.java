package com.java;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DataRetriever retriever = new DataRetriever();

        System.out.println("--- Q1 : Total par facture ---");
        retriever.findInvoiceTotals(false).forEach(System.out::println);

        System.out.println("\n--- Q2 : Factures CONFIRMED et PAID ---");
        retriever.findInvoiceTotals(true).forEach(System.out::println);

        System.out.println("\n--- Q3 : Totaux cumulés ---");
        InvoiceStatusTotal statusTotals = retriever.computeStatusTotals();
        if (statusTotals != null) statusTotals.display();

        System.out.println("\n--- Q4 : CA Pondéré ---");
        System.out.println(String.format("%.2f", retriever.computeWeightedTurnover()));

        System.out.println("\n--- Q5-A : HT, TVA et TTC ---");
        retriever.findInvoiceTaxSummaries().forEach(System.out::println);

        System.out.println("\n--- Q5-B : CA TTC Pondéré ---");
        System.out.println(String.format("%.2f", retriever.computeWeightedTurnoverTtc()));
    }
}