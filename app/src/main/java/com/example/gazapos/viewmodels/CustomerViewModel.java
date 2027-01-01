package com.example.gazapos.viewmodels;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.gazapos.entities.Customer;
import com.example.gazapos.repositories.CustomerRepository;
import java.util.List;

public class CustomerViewModel extends AndroidViewModel {

    private CustomerRepository repository;

    public CustomerViewModel(@NonNull Application application) {
        super(application);
        repository = new CustomerRepository(application);
    }

    public LiveData<List<Customer>> getAllCustomers() {
        return repository.getAllCustomers();
    }

    public LiveData<List<Customer>> getCustomersWithDebt() {
        return repository.getCustomersWithDebt();
    }
}
