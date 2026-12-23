package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.gazapos.entities.Product;

import java.util.List;

@Dao
public interface ProductDao {
    @Insert
    void insert(Product product);
    @Update
    void update(Product product);
    @Delete
    void delete(Product product);
    @Query("SELECT * FROM Product ORDER BY name ASC")
    LiveData<List<Product>> getAllProducts();
    @Query("SELECT * FROM Product WHERE id = :id")
    LiveData<Product> getProductById(int id);
    @Query("SELECT * FROM Product WHERE isActive = 1 ORDER BY name ASC")
    LiveData<List<Product>> getActiveProducts();

    @Query("SELECT * FROM Product WHERE categoryId = :categoryId ORDER BY name ASC")
    LiveData<List<Product>> getProductsByCategoryId(int categoryId);

    @Query("SELECT * FROM Product WHERE quantity <= minStock ORDER BY name ASC")
    LiveData<List<Product>> getLowStockProducts();
    @Query("SELECT * FROM Product WHERE (name LIKE '%' || :searchQuery || '%' OR code LIKE '%' || :searchQuery || '%') AND isActive = 1")
    LiveData<List<Product>> searchActiveProducts(String searchQuery);
    @Query("SELECT * FROM Product WHERE code = :code LIMIT 1")
    LiveData<Product> getProductByCode(String code);
}
