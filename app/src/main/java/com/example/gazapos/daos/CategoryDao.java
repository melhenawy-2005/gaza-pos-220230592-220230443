package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.gazapos.entities.Category;

import java.util.List;

@Dao
public interface CategoryDao {
    @Insert
    void insert(Category category);
    @Update
    void update(Category category);
    @Delete
    void delete(Category category);
    @Query("SELECT * FROM Category")
    LiveData<List<Category>> getAllCategories();
    @Query("SELECT * FROM Category WHERE id = :id")
    LiveData<Category> getCategoryById(int id);
}

