package com.java;

import java.math.BigDecimal;

public class InvoiceLine {

    private Integer id;
    private Integer invoiceId;
    private String label;
    private Integer quantity;
    private BigDecimal unitPrice;

    public InvoiceLine() {
    }

    public InvoiceLine(Integer id,
                       Integer invoiceId,
                       String label,
                       Integer quantity,
                       BigDecimal unitPrice) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.label = label;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Integer getId() {
        return id;
    }

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public String getLabel() {
        return label;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setInvoiceId(Integer invoiceId) {
        this.invoiceId = invoiceId;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}
