package com.example.gazapos.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "stockmovement",
        foreignKeys = @ForeignKey(entity = Product.class, parentColumns = "id", childColumns = "productId", onDelete = ForeignKey.RESTRICT),
        indices = {@Index("productId")})

public class StockMovement {
    public static final String RESTOCK = "RESTOCK";
    public static final String ADJUST = "ADJUST";

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int productId;
    private double change;
    @NonNull
    private String reason;
    @NonNull
    private String dateTime;
    private String note;

    public StockMovement(int productId, double change, String reason, String dateTime, String note) {
        this.productId = productId;
        this.change = change;
        this.reason = reason;
        this.dateTime = dateTime;
        this.note = note;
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
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

}