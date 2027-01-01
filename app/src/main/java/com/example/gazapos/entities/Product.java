package com.example.gazapos.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "product",
        foreignKeys = @ForeignKey(entity = Category.class, parentColumns = "id", childColumns = "categoryId", onDelete = ForeignKey.RESTRICT),
        indices = {@Index("categoryId")})

public class Product {
    public static final String PIECE = "PIECE";
    public static final String KG = "KG";
    public static final String BOX = "BOX";

    @PrimaryKey(autoGenerate = true)
    private int id;
    @NonNull
    private String name;
    private String code;
    private int categoryId;
    private double buyPrice;
    private double sellPrice;
    private double quantity;
    @NonNull
    private String unit;
    private double minStock;
    private boolean isActive;

    public Product(String name, String code, int categoryId, double buyPrice, double sellPrice, double quantity, String unit, double minStock, boolean isActive) {
        this.name = name;
        this.code = code;
        this.categoryId = categoryId;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
        this.quantity = quantity;
        this.unit = unit;
        this.minStock = minStock;
        this.isActive = isActive;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public double getBuyPrice() { return buyPrice; }
    public void setBuyPrice(double buyPrice) { this.buyPrice = buyPrice; }

    public double getSellPrice() { return sellPrice; }
    public void setSellPrice(double sellPrice) { this.sellPrice = sellPrice; }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public double getMinStock() { return minStock; }
    public void setMinStock(double minStock) { this.minStock = minStock; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}