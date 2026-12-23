package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.gazapos.entities.Invoice;

import java.util.List;

@Dao
public interface InvoiceDao {
    @Insert
    long insert(Invoice invoice);
    @Update
    void update(Invoice invoice);
    @Delete
    void delete(Invoice invoice);
    @Query("SELECT * FROM Invoice ORDER BY id DESC")
    LiveData<List<Invoice>> getAllInvoices();
    @Query("SELECT * FROM Invoice WHERE id = :id")
    LiveData<Invoice> getInvoiceById(int id);
    @Query("SELECT * FROM Invoice WHERE paymentMethod = :paymentMethod ORDER BY id DESC")
    LiveData<List<Invoice>> getInvoicesByPaymentMethod(String paymentMethod);
    @Query("SELECT * FROM Invoice ORDER BY id DESC LIMIT 5")
    LiveData<List<Invoice>> getLast5Invoices();
    @Query("SELECT * FROM Invoice WHERE customerId = :customerId ORDER BY id DESC")
    LiveData<List<Invoice>> getInvoicesByCustomerId(int customerId);
}
