package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.gazapos.entities.Category;
import com.example.gazapos.entities.CategoryWithCount;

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
    @Query("SELECT *, (SELECT COUNT(*) FROM Product WHERE categoryId = Category.id) AS productCount " +
            "FROM Category WHERE name LIKE '%' || :search || '%' ORDER BY name")
    LiveData<List<CategoryWithCount>> searchWithCount(String search);
    @Query("SELECT COUNT(*) FROM Category WHERE name = :name COLLATE NOCASE AND id != :id")
    int countOthersWithName(String name, int id);

    @Transaction
    default boolean saveIfUnique(Category category) {
        if (countOthersWithName(category.getName(), category.getId()) > 0) {
            return false;
        }
        if (category.getId() == 0) {
            insert(category);
        } else {
            update(category);
        }
        return true;
    }
}

