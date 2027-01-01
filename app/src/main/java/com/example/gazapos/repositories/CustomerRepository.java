package com.example.gazapos.repositories;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.gazapos.daos.CustomerDao;
import com.example.gazapos.database.AppDatabase;
import com.example.gazapos.entities.Customer;
import java.util.List;

public class CustomerRepository {

    private CustomerDao customerDao;

    public CustomerRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        customerDao = db.customerDao();
    }

    public LiveData<List<Customer>> getAllCustomers() {
        return customerDao.getAllCustomers();
    }

    public LiveData<List<Customer>> getCustomersWithDebt() {
        return customerDao.getCustomersWithDebt();
    }
}
