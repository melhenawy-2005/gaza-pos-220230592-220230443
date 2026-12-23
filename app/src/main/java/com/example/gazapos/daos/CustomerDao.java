package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.gazapos.entities.Customer;

import java.util.List;

@Dao
public interface CustomerDao {
    @Insert
    void insert(Customer customer);
    @Update
    void update(Customer customer);
    @Delete
    void delete(Customer customer);
    @Query("SELECT * FROM Customer")
    LiveData<List<Customer>> getAllCustomers();
    @Query("SELECT * FROM Customer WHERE id = :id")
    LiveData<Customer> getCustomerById(int id);
    @Query("SELECT * FROM Customer WHERE debtBalance > 0 ORDER BY debtBalance DESC")
    LiveData<List<Customer>> getCustomersWithDebt();
    @Query("SELECT * FROM Customer WHERE name LIKE '%' || :searchQuery || '%' OR phone LIKE '%' || :searchQuery || '%'")
    LiveData<List<Customer>> searchCustomers(String searchQuery);
}