package com.example.gazapos.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "stock_movements",
        foreignKeys = @ForeignKey(entity = Product.class, parentColumns = "id", childColumns = "productId", onDelete = ForeignKey.RESTRICT),
        indices = {@Index("productId")})

public class StockMovement {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int productId;
    private double change;
    private String reason;
    private String dateTime;

    public StockMovement(int productId, double change, String reason, String dateTime) {
        this.productId = productId;
        this.change = change;
        this.reason = reason;
        this.dateTime = dateTime;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public double getChange() { return change; }
    public void setChange(double change) { this.change = change; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
}