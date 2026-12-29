package com.example.gazapos.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "invoice",
        foreignKeys = @ForeignKey(entity = Customer.class, parentColumns = "id", childColumns = "customerId", onDelete = ForeignKey.RESTRICT),
        indices = {@Index("customerId"),
                   @Index(value = "number", unique = true)})

public class Invoice {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @NonNull
    private String number;
    @NonNull
    private String dateTime;
    private Integer customerId;
    private double subtotal;
    private double discount;
    private double total;
    @NonNull
    private String paymentMethod;
    @NonNull
    private String status;

    public Invoice(String number, String dateTime, Integer customerId, double subtotal, double discount, double total, String paymentMethod, String status) {
        this.number = number;
        this.dateTime = dateTime;
        this.customerId = customerId;
        this.subtotal = subtotal;
        this.discount = discount;
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}