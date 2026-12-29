package com.example.gazapos.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.gazapos.MainActivity;
import com.example.gazapos.daos.CategoryDao;
import com.example.gazapos.daos.CustomerDao;
import com.example.gazapos.daos.InvoiceDao;
import com.example.gazapos.daos.InvoiceItemDao;
import com.example.gazapos.daos.MerchantDao;
import com.example.gazapos.daos.PaymentDao;
import com.example.gazapos.daos.ProductDao;
import com.example.gazapos.daos.StockMovementDao;

import com.example.gazapos.entities.Category;
import com.example.gazapos.entities.Customer;
import com.example.gazapos.entities.Invoice;
import com.example.gazapos.entities.InvoiceItem;
import com.example.gazapos.entities.Merchant;
import com.example.gazapos.entities.Payment;
import com.example.gazapos.entities.Product;
import com.example.gazapos.entities.StockMovement;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Category.class, Product.class, Customer.class, Invoice.class, InvoiceItem.class, Payment.class, StockMovement.class, Merchant.class},
        version = 1,
        exportSchema = false)

public abstract class AppDatabase extends RoomDatabase {


    public abstract CategoryDao categoryDao();
    public abstract ProductDao productDao();
    public abstract CustomerDao customerDao();
    public abstract InvoiceDao invoiceDao();
    public abstract InvoiceItemDao invoiceItemDao();
    public abstract PaymentDao paymentDao();
    public abstract StockMovementDao stockMovementDao();
    public abstract MerchantDao merchantDao();

    private static volatile AppDatabase INSTANCE;

    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "gaza_pos_database"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}