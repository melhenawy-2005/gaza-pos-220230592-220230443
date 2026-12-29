package com.example.gazapos.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "payment",
        foreignKeys = {@ForeignKey(entity = Invoice.class, parentColumns = "id", childColumns = "invoiceId"),
                       @ForeignKey(entity = Customer.class, parentColumns = "id", childColumns = "customerId", onDelete = ForeignKey.RESTRICT)},
        indices = {@Index("invoiceId"), @Index("customerId")})

public class Payment {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private Integer invoiceId;
    private Integer customerId;
    private double amount;
    @NonNull
    private String method;
    private String providerName;
    private String referenceNo;
    @NonNull
    private String dateTime;
    @NonNull
    private String type;

    public Payment(Integer invoiceId, Integer customerId, double amount, String method, String providerName, String referenceNo, String dateTime, String type) {
        this.invoiceId = invoiceId;
        this.customerId = customerId;
        this.amount = amount;
        this.method = method;
        this.providerName = providerName;
        this.referenceNo = referenceNo;
        this.dateTime = dateTime;
        this.type = type;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Integer getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Integer invoiceId) { this.invoiceId = invoiceId; }

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getProviderName() { return providerName; }
    public void setProviderName(String providerName) { this.providerName = providerName; }

    public String getReferenceNo() { return referenceNo; }
    public void setReferenceNo(String referenceNo) { this.referenceNo = referenceNo; }

    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}