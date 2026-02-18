package com.java;

import java.util.Objects;

public class Invoice {
    private Integer id;
    private String customerName;
    private InvoiceStatus status;

    public Invoice(Integer id, String customerName, InvoiceStatus status) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public void setStatus(InvoiceStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Invoice invoice = (Invoice) o;
        return Objects.equals(id, invoice.id) && Objects.equals(customerName, invoice.customerName) && status == invoice.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerName, status);
    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", status=" + status +
                '}';
    }
}
