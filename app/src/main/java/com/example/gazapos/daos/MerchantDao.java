package com.example.gazapos.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.gazapos.entities.Merchant;

@Dao
public interface MerchantDao {
    @Insert
    long insert(Merchant merchant);
    @Update
    void update(Merchant merchant);
    @Delete
    void delete(Merchant merchant);
    @Query("SELECT * FROM Merchant LIMIT 1")
    LiveData<Merchant> getMerchant();
    @Query("SELECT * FROM Merchant WHERE id = :id")
    LiveData<Merchant> getMerchantById(int id);
}
