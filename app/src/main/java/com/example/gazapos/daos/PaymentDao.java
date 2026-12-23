package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.gazapos.entities.Payment;

import java.util.List;

@Dao
public interface PaymentDao {
    @Insert
    long insert(Payment payment);
    @Update
    void update(Payment payment);
    @Delete
    void delete(Payment payment);

    @Query("SELECT * FROM Payment ORDER BY id DESC")
    LiveData<List<Payment>> getAllPayments();
    @Query("SELECT * FROM Payment WHERE id = :id")
    LiveData<Payment> getPaymentById(int id);
    @Query("SELECT * FROM Payment WHERE customerId = :customerId ORDER BY id DESC")
    LiveData<List<Payment>> getPaymentsByCustomerId(int customerId);
    @Query("SELECT * FROM Payment WHERE invoiceId = :invoiceId ORDER BY id DESC")
    LiveData<List<Payment>> getPaymentsByInvoiceId(int invoiceId);
}