package com.example.gazapos.repositories;

import android.app.Application;
import android.database.sqlite.SQLiteConstraintException;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.gazapos.daos.CategoryDao;
import com.example.gazapos.daos.CustomerDao;
import com.example.gazapos.daos.InvoiceDao;
import com.example.gazapos.daos.InvoiceItemDao;
import com.example.gazapos.daos.MerchantDao;
import com.example.gazapos.daos.PaymentDao;
import com.example.gazapos.daos.ProductDao;
import com.example.gazapos.daos.StockMovementDao;
import com.example.gazapos.database.AppDatabase;
import com.example.gazapos.entities.Category;
import com.example.gazapos.entities.CategoryWithCount;
import com.example.gazapos.entities.Customer;
import com.example.gazapos.entities.Invoice;
import com.example.gazapos.entities.InvoiceItem;
import com.example.gazapos.entities.Merchant;
import com.example.gazapos.entities.Payment;
import com.example.gazapos.entities.Product;
import com.example.gazapos.entities.StockMovement;

import java.util.List;

public class MyRepository {

    public static final int SAVED = 0;
    public static final int CODE_EXISTS = 1;
    public static final int UNIT_NOT_ALLOWED = 2;

    private CategoryDao categoryDao;
    private ProductDao productDao;
    private CustomerDao customerDao;
    private InvoiceDao invoiceDao;
    private InvoiceItemDao invoiceItemDao;
    private PaymentDao paymentDao;
    private StockMovementDao stockMovementDao;
    private MerchantDao merchantDao;

    public MyRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        categoryDao = db.categoryDao();
        productDao = db.productDao();
        customerDao = db.customerDao();
        invoiceDao = db.invoiceDao();
        invoiceItemDao = db.invoiceItemDao();
        paymentDao = db.paymentDao();
        stockMovementDao = db.stockMovementDao();
        merchantDao = db.merchantDao();
    }

    public void insertCategory(Category category) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            categoryDao.insert(category);
        });
    }

    public void updateCategory(Category category) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            categoryDao.update(category);
        });
    }

    public LiveData<Boolean> saveCategory(Category category) {
        MutableLiveData<Boolean> result = new MutableLiveData<>();
        AppDatabase.databaseWriteExecutor.execute(() -> {
            result.postValue(categoryDao.saveIfUnique(category));
        });
        return result;
    }

    public LiveData<Boolean> deleteCategory(Category category) {
        MutableLiveData<Boolean> result = new MutableLiveData<>();
        AppDatabase.databaseWriteExecutor.execute(() -> {
            try {
                categoryDao.delete(category);
                result.postValue(true);
            } catch (SQLiteConstraintException e) {
                result.postValue(false);
            }
        });
        return result;
    }

    public LiveData<List<CategoryWithCount>> searchCategories(String search) {
        return categoryDao.searchWithCount(search);
    }

    public LiveData<List<Category>> getAllCategories() {
        return categoryDao.getAllCategories();
    }

    public LiveData<Category> getCategoryById(int id) {
        return categoryDao.getCategoryById(id);
    }

    public void insertProduct(Product product) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            productDao.insert(product);
        });
    }

    public void updateProduct(Product product) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            productDao.update(product);
        });
    }

    public LiveData<Boolean> deleteProduct(Product product) {
        MutableLiveData<Boolean> result = new MutableLiveData<>();
        AppDatabase.databaseWriteExecutor.execute(() -> {
            try {
                productDao.deleteWithMovements(product);
                result.postValue(true);
            } catch (SQLiteConstraintException e) {
                result.postValue(false);
            }
        });
        return result;
    }

    public void restock(int productId, double added, double buyPrice, String dateTime) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            productDao.restock(productId, added, buyPrice, dateTime);
        });
    }

    public LiveData<Boolean> adjustStock(int productId, double counted, String reason, String dateTime) {
        MutableLiveData<Boolean> result = new MutableLiveData<>();
        AppDatabase.databaseWriteExecutor.execute(() -> {
            result.postValue(productDao.adjust(productId, counted, reason, dateTime));
        });
        return result;
    }

    public LiveData<Integer> addProduct(Product product, String dateTime, String note) {
        MutableLiveData<Integer> result = new MutableLiveData<>();
        AppDatabase.databaseWriteExecutor.execute(() -> {
            boolean saved = productDao.addProduct(product, dateTime, note);
            result.postValue(saved ? SAVED : CODE_EXISTS);
        });
        return result;
    }

    public LiveData<Integer> editProduct(Product product) {
        MutableLiveData<Integer> result = new MutableLiveData<>();
        AppDatabase.databaseWriteExecutor.execute(() -> {
            if (!productDao.canUseUnit(product.getId(), product.getUnit())) {
                result.postValue(UNIT_NOT_ALLOWED);
            } else if (productDao.editProduct(product)) {
                result.postValue(SAVED);
            } else {
                result.postValue(CODE_EXISTS);
            }
        });
        return result;
    }

    public LiveData<List<Product>> getAllProducts() {
        return productDao.getAllProducts();
    }

    public LiveData<Product> getProductById(int id) {
        return productDao.getProductById(id);
    }

    public void insertCustomer(Customer customer) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            customerDao.insert(customer);
        });
    }

    public void updateCustomer(Customer customer) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            customerDao.update(customer);
        });
    }

    public void deleteCustomer(Customer customer) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            customerDao.delete(customer);
        });
    }

    public LiveData<List<Customer>> getAllCustomers() {
        return customerDao.getAllCustomers();
    }

    public LiveData<List<Customer>> getCustomersWithDebt() {
        return customerDao.getCustomersWithDebt();
    }

    public LiveData<Customer> getCustomerById(int id) {
        return customerDao.getCustomerById(id);
    }

    public void insertInvoice(Invoice invoice) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            invoiceDao.insert(invoice);
        });
    }

    public void updateInvoice(Invoice invoice) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            invoiceDao.update(invoice);
        });
    }

    public void deleteInvoice(Invoice invoice) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            invoiceDao.delete(invoice);
        });
    }

    public LiveData<List<Invoice>> getAllInvoices() {
        return invoiceDao.getAllInvoices();
    }

    public LiveData<Invoice> getInvoiceById(int id) {
        return invoiceDao.getInvoiceById(id);
    }

    public void insertInvoiceItem(InvoiceItem invoiceItem) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            invoiceItemDao.insert(invoiceItem);
        });
    }

    public void updateInvoiceItem(InvoiceItem invoiceItem) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            invoiceItemDao.update(invoiceItem);
        });
    }

    public void deleteInvoiceItem(InvoiceItem invoiceItem) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            invoiceItemDao.delete(invoiceItem);
        });
    }

    public LiveData<List<InvoiceItem>> getItemsByInvoiceId(int invoiceId) {
        return invoiceItemDao.getItemsByInvoiceId(invoiceId);
    }

    public void insertPayment(Payment payment) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            paymentDao.insert(payment);
        });
    }

    public void updatePayment(Payment payment) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            paymentDao.update(payment);
        });
    }

    public void deletePayment(Payment payment) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            paymentDao.delete(payment);
        });
    }

    public LiveData<List<Payment>> getAllPayments() {
        return paymentDao.getAllPayments();
    }

    public LiveData<Payment> getPaymentById(int id) {
        return paymentDao.getPaymentById(id);
    }

    public void insertStockMovement(StockMovement stockMovement) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            stockMovementDao.insert(stockMovement);
        });
    }

    public void updateStockMovement(StockMovement stockMovement) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            stockMovementDao.update(stockMovement);
        });
    }

    public void deleteStockMovement(StockMovement stockMovement) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            stockMovementDao.delete(stockMovement);
        });
    }

    public LiveData<List<StockMovement>> getAllStockMovements() {
        return stockMovementDao.getAllStockMovements();
    }

    public LiveData<List<StockMovement>> getMovementsByProductId(int productId) {
        return stockMovementDao.getMovementsByProductId(productId);
    }

    public LiveData<StockMovement> getStockMovementById(int id) {
        return stockMovementDao.getStockMovementById(id);
    }

    public void insertMerchant(Merchant merchant) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            merchantDao.insert(merchant);
        });
    }

    public void updateMerchant(Merchant merchant) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            merchantDao.update(merchant);
        });
    }

    public void deleteMerchant(Merchant merchant) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            merchantDao.delete(merchant);
        });
    }

    public LiveData<Merchant> getMerchant() {
        return merchantDao.getMerchant();
    }
}
