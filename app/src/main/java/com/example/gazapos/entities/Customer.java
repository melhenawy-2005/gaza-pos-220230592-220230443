package com.example.gazapos.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity(tableName = "customer")
public class Customer {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @NonNull
    private String name;
    private String phone;
    private String notes;
    private double debtBalance;
    private String reminderDate;

    public Customer(String name, String phone, String notes, double debtBalance, String reminderDate) {
        this.name = name;
        this.phone = phone;
        this.notes = notes;
        this.debtBalance = debtBalance;
        this.reminderDate = reminderDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public double getDebtBalance() { return debtBalance; }
    public void setDebtBalance(double debtBalance) { this.debtBalance = debtBalance; }

    public String getReminderDate() { return reminderDate; }
    public void setReminderDate(String reminderDate) { this.reminderDate = reminderDate; }
}