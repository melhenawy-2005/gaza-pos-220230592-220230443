package com.example.gazapos.entities;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.jetbrains.annotations.NotNull;

@Entity
public class Merchant {

    @PrimaryKey(autoGenerate = true)
    private int id;
    @NonNull
    private String shopName;
    private String shopPhone;
    private String shopAddress;
    @NonNull
    private String pinHash;
    @NonNull
    private String merchantPhone;
    private double defaultMinStock;
    private boolean lowStockNotificationsEnabled;

    public Merchant(String shopName, String shopPhone, String shopAddress, String pinHash, String merchantPhone, double defaultMinStock, boolean lowStockNotificationsEnabled) {
        this.shopName = shopName;
        this.shopPhone = shopPhone;
        this.shopAddress = shopAddress;
        this.pinHash = pinHash;
        this.merchantPhone = merchantPhone;
        this.defaultMinStock = defaultMinStock;
        this.lowStockNotificationsEnabled = lowStockNotificationsEnabled;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getShopPhone() { return shopPhone; }
    public void setShopPhone(String shopPhone) { this.shopPhone = shopPhone; }

    public String getShopAddress() { return shopAddress; }
    public void setShopAddress(String shopAddress) { this.shopAddress = shopAddress; }

    public String getPinHash() { return pinHash; }
    public void setPinHash(String pinHash) { this.pinHash = pinHash; }

    public String getMerchantPhone() { return merchantPhone; }
    public void setMerchantPhone(String merchantPhone) { this.merchantPhone = merchantPhone; }

    public double getDefaultMinStock() { return defaultMinStock; }
    public void setDefaultMinStock(double defaultMinStock) { this.defaultMinStock = defaultMinStock; }

    public boolean isLowStockNotificationsEnabled() { return lowStockNotificationsEnabled; }
    public void setLowStockNotificationsEnabled(boolean lowStockNotificationsEnabled) { this.lowStockNotificationsEnabled = lowStockNotificationsEnabled; }
}