package com.java;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class DataRetriever {

    public List<InvoiceTotal> findInvoiceTotals(boolean onlyConfirmedAndPaid) {
        DBConnection dbConnection = new DBConnection();
        List<InvoiceTotal> totals = new ArrayList<>();
        String sql = "SELECT i.id, i.customer_name, i.status, SUM(il.quantity * il.unit_price) as total " +
                "FROM invoice i " +
                "JOIN invoice_line il ON i.id = il.invoice_id ";

        if (onlyConfirmedAndPaid) {
            sql += "WHERE i.status IN ('CONFIRMED', 'PAID') ";
        }

        sql += "GROUP BY i.id, i.customer_name, i.status";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                totals.add(new InvoiceTotal(
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        InvoiceStatus.valueOf(rs.getString("status")),
                        rs.getDouble("total")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return totals;
    }


    public InvoiceStatusTotal computeStatusTotals() {
        DBConnection dbConnection = new DBConnection();
        String sql = "SELECT " +
                "SUM(CASE WHEN i.status = 'PAID' THEN il.quantity * il.unit_price ELSE 0 END) as total_paid, " +
                "SUM(CASE WHEN i.status = 'CONFIRMED' THEN il.quantity * il.unit_price ELSE 0 END) as total_confirmed, " +
                "SUM(CASE WHEN i.status = 'DRAFT' THEN il.quantity * il.unit_price ELSE 0 END) as total_draft " +
                "FROM invoice i " +
                "JOIN invoice_line il ON i.id = il.invoice_id";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return new InvoiceStatusTotal(
                        rs.getDouble("total_paid"),
                        rs.getDouble("total_confirmed"),
                        rs.getDouble("total_draft")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }


    public Double computeWeightedTurnover() {
        DBConnection dbConnection = new DBConnection();
        String sql = "SELECT SUM((il.quantity * il.unit_price) * CASE " +
                "WHEN i.status = 'PAID' THEN 1.0 " +
                "WHEN i.status = 'CONFIRMED' THEN 0.5 " +
                "ELSE 0 END) as weighted_total " +
                "FROM invoice i " +
                "JOIN invoice_line il ON i.id = il.invoice_id";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("weighted_total");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0.0;
    }

    public List<InvoiceTaxSummary> findInvoiceTaxSummaries() {
        DBConnection dbConnection = new DBConnection();
        List<InvoiceTaxSummary> summaries = new ArrayList<>();
        String sql = "SELECT i.id, " +
                "SUM(il.quantity * il.unit_price) as total_ht, " +
                "SUM(il.quantity * il.unit_price) * (t.rate / 100) as total_tva, " +
                "SUM(il.quantity * il.unit_price) * (1 + t.rate / 100) as total_ttc " +
                "FROM invoice i " +
                "JOIN invoice_line il ON i.id = il.invoice_id " +
                "CROSS JOIN (SELECT rate FROM tax_config WHERE label = 'TVA STANDARD') t " +
                "GROUP BY i.id, t.rate";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                summaries.add(new InvoiceTaxSummary(
                        rs.getInt("id"),
                        rs.getDouble("total_ht"),
                        rs.getDouble("total_tva"),
                        rs.getDouble("total_ttc")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return summaries;
    }

    public BigDecimal computeWeightedTurnoverTtc() {
        DBConnection dbConnection = new DBConnection();
        String sql = "SELECT SUM((il.quantity * il.unit_price * (1 + t.rate / 100)) * CASE " +
                "WHEN i.status = 'PAID' THEN 1.0 " +
                "WHEN i.status = 'CONFIRMED' THEN 0.5 " +
                "ELSE 0 END) as weighted_ttc " +
                "FROM invoice i " +
                "JOIN invoice_line il ON i.id = il.invoice_id " +
                "CROSS JOIN (SELECT rate FROM tax_config WHERE label = 'TVA STANDARD') t";

        try (Connection conn = dbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal("weighted_ttc");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return BigDecimal.ZERO;
    }
}