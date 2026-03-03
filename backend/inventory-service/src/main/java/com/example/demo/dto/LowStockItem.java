package com.example.demo.dto;

public class LowStockItem {
    private String sku;
    private int quantity;
    private int reorderLevel;

    public LowStockItem(String sku, int quantity, int reorderLevel) {
        this.sku = sku;
        this.quantity = quantity;
        this.reorderLevel = reorderLevel;
    }

    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public int getReorderLevel() { return reorderLevel; }
}