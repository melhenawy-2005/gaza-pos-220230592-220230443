package com.example.gazapos.viewmodels;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.gazapos.entities.Category;
import com.example.gazapos.entities.CategoryWithCount;
import com.example.gazapos.entities.Customer;
import com.example.gazapos.entities.Invoice;
import com.example.gazapos.entities.InvoiceItem;
import com.example.gazapos.entities.Merchant;
import com.example.gazapos.entities.Payment;
import com.example.gazapos.entities.Product;
import com.example.gazapos.entities.StockMovement;
import com.example.gazapos.repositories.MyRepository;

import java.util.List;

public class MyViewModel extends AndroidViewModel {

    private MyRepository repository;

    public MyViewModel(@NonNull Application application) {
        super(application);
        repository = new MyRepository(application);
    }

    public void insertCategory(Category category) {
        repository.insertCategory(category);
    }

    public void updateCategory(Category category) {
        repository.updateCategory(category);
    }

    public LiveData<Boolean> saveCategory(Category category) {
        return repository.saveCategory(category);
    }

    public LiveData<Boolean> deleteCategory(Category category) {
        return repository.deleteCategory(category);
    }

    public LiveData<List<CategoryWithCount>> searchCategories(String search) {
        return repository.searchCategories(search);
    }

    public LiveData<List<Category>> getAllCategories() {
        return repository.getAllCategories();
    }

    public LiveData<Category> getCategoryById(int id) {
        return repository.getCategoryById(id);
    }

    public void insertProduct(Product product) {
        repository.insertProduct(product);
    }

    public void updateProduct(Product product) {
        repository.updateProduct(product);
    }

    public LiveData<Boolean> deleteProduct(Product product) {
        return repository.deleteProduct(product);
    }

    public void restock(int productId, double added, double buyPrice, String dateTime) {
        repository.restock(productId, added, buyPrice, dateTime);
    }

    public LiveData<Boolean> adjustStock(int productId, double counted, String reason, String dateTime) {
        return repository.adjustStock(productId, counted, reason, dateTime);
    }

    public LiveData<Integer> addProduct(Product product, String dateTime, String note) {
        return repository.addProduct(product, dateTime, note);
    }

    public LiveData<Integer> editProduct(Product product) {
        return repository.editProduct(product);
    }

    public LiveData<List<Product>> getAllProducts() {
        return repository.getAllProducts();
    }

    public LiveData<Product> getProductById(int id) {
        return repository.getProductById(id);
    }

    public void insertCustomer(Customer customer) {
        repository.insertCustomer(customer);
    }

    public void updateCustomer(Customer customer) {
        repository.updateCustomer(customer);
    }

    public void deleteCustomer(Customer customer) {
        repository.deleteCustomer(customer);
    }

    public LiveData<List<Customer>> getAllCustomers() {
        return repository.getAllCustomers();
    }

    public LiveData<List<Customer>> getCustomersWithDebt() {
        return repository.getCustomersWithDebt();
    }

    public LiveData<Customer> getCustomerById(int id) {
        return repository.getCustomerById(id);
    }

    public void insertInvoice(Invoice invoice) {
        repository.insertInvoice(invoice);
    }

    public void updateInvoice(Invoice invoice) {
        repository.updateInvoice(invoice);
    }

    public void deleteInvoice(Invoice invoice) {
        repository.deleteInvoice(invoice);
    }

    public LiveData<List<Invoice>> getAllInvoices() {
        return repository.getAllInvoices();
    }

    public LiveData<Invoice> getInvoiceById(int id) {
        return repository.getInvoiceById(id);
    }

    public void insertInvoiceItem(InvoiceItem invoiceItem) {
        repository.insertInvoiceItem(invoiceItem);
    }

    public void updateInvoiceItem(InvoiceItem invoiceItem) {
        repository.updateInvoiceItem(invoiceItem);
    }

    public void deleteInvoiceItem(InvoiceItem invoiceItem) {
        repository.deleteInvoiceItem(invoiceItem);
    }

    public LiveData<List<InvoiceItem>> getItemsByInvoiceId(int invoiceId) {
        return repository.getItemsByInvoiceId(invoiceId);
    }

    public void insertPayment(Payment payment) {
        repository.insertPayment(payment);
    }

    public void updatePayment(Payment payment) {
        repository.updatePayment(payment);
    }

    public void deletePayment(Payment payment) {
        repository.deletePayment(payment);
    }

    public LiveData<List<Payment>> getAllPayments() {
        return repository.getAllPayments();
    }

    public LiveData<Payment> getPaymentById(int id) {
        return repository.getPaymentById(id);
    }

    public void insertStockMovement(StockMovement stockMovement) {
        repository.insertStockMovement(stockMovement);
    }

    public void updateStockMovement(StockMovement stockMovement) {
        repository.updateStockMovement(stockMovement);
    }

    public void deleteStockMovement(StockMovement stockMovement) {
        repository.deleteStockMovement(stockMovement);
    }

    public LiveData<List<StockMovement>> getAllStockMovements() {
        return repository.getAllStockMovements();
    }

    public LiveData<List<StockMovement>> getMovementsByProductId(int productId) {
        return repository.getMovementsByProductId(productId);
    }

    public LiveData<StockMovement> getStockMovementById(int id) {
        return repository.getStockMovementById(id);
    }

    public void insertMerchant(Merchant merchant) {
        repository.insertMerchant(merchant);
    }

    public void updateMerchant(Merchant merchant) {
        repository.updateMerchant(merchant);
    }

    public void deleteMerchant(Merchant merchant) {
        repository.deleteMerchant(merchant);
    }

    public LiveData<Merchant> getMerchant() {
        return repository.getMerchant();
    }
}
