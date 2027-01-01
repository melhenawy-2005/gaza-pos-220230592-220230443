package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.gazapos.entities.Product;
import com.example.gazapos.entities.StockMovement;

import java.util.List;

@Dao
public interface ProductDao {
    @Insert
    long insert(Product product);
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

    @Query("SELECT * FROM Product WHERE id = :id")
    Product findById(int id);
    @Query("SELECT COUNT(*) FROM Product WHERE code = :code AND id != :id")
    int countOthersWithCode(String code, int id);
    @Insert
    void insertMovement(StockMovement movement);

    @Transaction
    default boolean addProduct(Product product, String dateTime, String note) {
        if (countOthersWithCode(product.getCode(), 0) > 0) {
            return false;
        }
        int id = (int) insert(product);
        if (product.getQuantity() > 0) {
            insertMovement(new StockMovement(id, product.getQuantity(),
                    StockMovement.RESTOCK, dateTime, note));
        }
        return true;
    }

    @Transaction
    default boolean editProduct(Product product) {
        if (countOthersWithCode(product.getCode(), product.getId()) > 0) {
            return false;
        }
        Product old = findById(product.getId());
        product.setQuantity(old.getQuantity());
        product.setActive(old.isActive());
        update(product);
        return true;
    }

    default boolean canUseUnit(int id, String unit) {
        return Product.KG.equals(unit) || findById(id).getQuantity() % 1 == 0;
    }
}
