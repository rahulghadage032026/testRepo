package com.example.billing;

import java.util.*;
import java.time.LocalDateTime;

public class InvoiceProcessor {

    // Frequently modified constants (high conflict probability)
    private static final double TAX_RATE = 0.18;
    private static final double DISCOUNT_RATE = 0.10;
    private static final String CURRENCY = "INR";

    private List<Item> items;
    private String customerName;
    private LocalDateTime createdAt;

    public InvoiceProcessor(String customerName) {
        this.customerName = customerName;
        this.items = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

    // Frequently edited method
    public void addItem(String name, int quantity, double price) {
        items.add(new Item(name, quantity, price));
    }

    // HIGH CONFLICT ZONE
    public double calculateTotal() {
        double subtotal = 0;

        for (Item item : items) {
            subtotal += item.getTotalPrice();
        }

        double discount = applyDiscount(subtotal);
        double taxedAmount = applyTax(subtotal - discount);

        return subtotal - discount + taxedAmount;
    }

    // Developers often tweak discount logic → conflict
    private double applyDiscount(double amount) {
        if (amount > 10000) {
            return amount * (DISCOUNT_RATE + 0.05);
        }
        return amount * DISCOUNT_RATE;
    }

    // Developers often tweak tax logic → conflict
    private double applyTax(double amount) {
        return amount * TAX_RATE;
    }

    // Frequently modified logging/formatting
    public void printInvoice() {
        System.out.println("------ INVOICE ------");
        System.out.println("Customer: " + customerName);
        System.out.println("Date: " + createdAt);
        System.out.println("---------------------");

        for (Item item : items) {
            System.out.println(item);
        }

        double total = calculateTotal();
        System.out.println("---------------------");
        System.out.println("TOTAL (" + CURRENCY + "): " + total);
    }

    // Nested class (another conflict hotspot)
    static class Item {
        private String name;
        private int quantity;
        private double price;

        public Item(String name, int quantity, double price) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public double getTotalPrice() {
            return quantity * price;
        }

        @Override
        public String toString() {
            return name + " | Qty: " + quantity + " | Price: " + price;
        }
    }

    // Simulated feature area (teams often edit here)
    public Map<String, Object> generateSummary() {
        Map<String, Object> summary = new HashMap<>();

        summary.put("customer", customerName);
        summary.put("itemCount", items.size());
        summary.put("total", calculateTotal());

        return summary;
    }

    // Another conflict-prone evolving method
    public void applyCoupon(String couponCode) {
        if (couponCode == null) return;

        switch (couponCode) {
            case "NEWUSER":
                System.out.println("Applying new user discount");
                break;
            case "FESTIVE":
                System.out.println("Applying festive discount");
                break;
            default:
                System.out.println("Invalid coupon");
        }
    }
}