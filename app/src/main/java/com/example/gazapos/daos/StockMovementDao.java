package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.gazapos.entities.StockMovement;

import java.util.List;

@Dao
public interface StockMovementDao {
    @Insert
    void insert(StockMovement stockMovement);
    @Update
    void update(StockMovement stockMovement);
    @Delete
    void delete(StockMovement stockMovement);
    @Query("SELECT * FROM StockMovement ORDER BY id DESC")
    LiveData<List<StockMovement>> getAllStockMovements();
    @Query("SELECT * FROM StockMovement WHERE id = :id")
    LiveData<StockMovement> getStockMovementById(int id);
    @Query("SELECT * FROM StockMovement WHERE productId = :productId ORDER BY id DESC")
    LiveData<List<StockMovement>> getMovementsByProductId(int productId);
}