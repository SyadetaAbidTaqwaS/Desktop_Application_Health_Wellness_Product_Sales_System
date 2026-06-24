package com.gstock.models;

public class CartItem {
    private String productId;
    private String productName;
    private double price;
    private int quantity;

    private javafx.beans.property.SimpleStringProperty productNameProperty;
    private javafx.beans.property.SimpleIntegerProperty quantityProperty;
    private javafx.beans.property.SimpleStringProperty priceFormattedProperty;
    private javafx.beans.property.SimpleStringProperty subtotalFormattedProperty;

    public CartItem(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;

        this.productNameProperty = new javafx.beans.property.SimpleStringProperty(productName);
        this.quantityProperty = new javafx.beans.property.SimpleIntegerProperty(quantity);
        this.priceFormattedProperty = new javafx.beans.property.SimpleStringProperty("Rp " + formatPrice(price));
        this.subtotalFormattedProperty = new javafx.beans.property.SimpleStringProperty(
                "Rp " + formatPrice(price * quantity));
    }

    // Getters
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return price * quantity;
    }

    // Property getters for TableView
    public javafx.beans.property.SimpleStringProperty productNameProperty() {
        return productNameProperty;
    }

    public javafx.beans.property.SimpleIntegerProperty quantityProperty() {
        return quantityProperty;
    }

    public javafx.beans.property.SimpleStringProperty priceFormattedProperty() {
        return priceFormattedProperty;
    }

    public javafx.beans.property.SimpleStringProperty subtotalFormattedProperty() {
        return subtotalFormattedProperty;
    }

    // Setters
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.quantityProperty.set(quantity);
        this.subtotalFormattedProperty.set("Rp " + formatPrice(price * quantity));
    }

    private String formatPrice(double price) {
        return String.format("%,.0f", price).replace(",", ".");
    }
}