package com.java;

import java.math.BigDecimal;

public class TaxConfig {

    private Integer id;
    private String label;
    private BigDecimal rate;

    public TaxConfig() {
    }

    public TaxConfig(Integer id, String label, BigDecimal rate) {
        this.id = id;
        this.label = label;
        this.rate = rate;
    }

    public Integer getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }
}
