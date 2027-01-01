# Gaza POS & Debt Manager

**An Offline Point of Sale and Debt Management Android Application for Small Shops in Gaza.**

Gaza POS & Debt Manager is an Android application designed to help small shop owners in Gaza manage their daily sales, products, inventory, invoices, customers, and debts in one place.

The application is designed to work fully offline. All data is stored locally on the device, allowing shop owners to continue managing their businesses without relying on an internet connection.

---

## Team Members

| Name | Student ID | GitHub |
|---|---|---|
| Maryam El Henawy | 220230592 | [@melhenawy-2005](https://github.com/melhenawy-2005) |
| Alaa Thabet | 220230443 | [@alaathabetip-ctrl](https://github.com/alaathabetip-ctrl) |

**Repository:** [gaza-pos-220230592-220230443](https://github.com/melhenawy-2005/gaza-pos-220230592-220230443)

---

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Main programming language |
| XML | User interface layouts |
| Android Studio | Development environment |
| Room Database | Local database storage |
| LiveData | Observing database changes |
| Fragments | Building and switching between screens |
| TabLayout & ViewPager2 | Switching between all customers and debtors |
| RecyclerView | Displaying lists |
| Custom Adapters | Managing list items |
| View Binding | Accessing UI components |
| Material Components | UI components and design |

**Minimum SDK:** Android 7.0 (API 24)  
**Java Compatibility:** Java 11

---

## UI Design & Color Palette

The application uses a Navy & Gold visual identity to provide a professional, clear, and consistent user experience.

| Color | Hex Code | Usage |
|---|---|---|
| Navy | `#172544` | Primary color |
| Dark Navy | `#0F1B36` | Primary variant and status bar |
| Gold | `#C6923A` | Accent color |
| Light Background | `#FDF8F1` | App background |
| White | `#FFFFFF` | Surfaces and text on primary color |

The user interface is in Arabic with Right-to-Left (RTL) layout support.

---

## Application Features

The application is planned to include the following main features:

1. **PIN Lock:** Protects the merchant's application with a four-digit PIN.
2. **Dashboard:** Displays an overview of sales, debts, and low-stock products.
3. **Products & Categories:** Allows the merchant to manage products and organize them into categories.
4. **Stock Management:** Supports restocking and adjusting product quantities.
5. **New Sale:** Allows the merchant to add products to a shopping cart.
6. **Checkout & Payments:** Supports cash, bank, e-wallet, debt, and split payments.
7. **Customers & Debts:** Manages customer information and outstanding balances.
8. **Invoices:** Stores sales records, displays invoice details, and supports returns.
9. **Notifications & Reminders:** Provides low-stock alerts and customer debt reminders.
10. **Reports:** Displays sales, profits, payment methods, best-selling products, and total debts.
11. **Settings:** Allows the merchant to manage shop information and application preferences.

---

## Application Screenshots

The project includes 15 screens. Actual screenshots will be added as the corresponding screens are implemented.

| # | Screen | Screenshot |
|---|---|---|
| 1 | PIN | `screenshots/01-pin.png` |
| 2 | Dashboard | `screenshots/02-dashboard.png` |
| 3 | New Sale | `screenshots/03-new-sale.png` |
| 4 | Checkout | `screenshots/04-checkout.png` |
| 5 | Products List | `screenshots/05-products-list.png` |
| 6 | Add/Edit Product | `screenshots/06-add-edit-product.png` |
| 7 | Product Details | `screenshots/07-product-details.png` |
| 8 | Categories | `screenshots/08-categories.png` |
| 9 | Customers List | `screenshots/09-customers-list.png` |
| 10 | Add/Edit Customer | `screenshots/10-add-edit-customer.png` |
| 11 | Customer Details | `screenshots/11-customer-details.png` |
| 12 | Invoices List | `screenshots/12-invoices-list.png` |
| 13 | Invoice Details | `screenshots/13-invoice-details.png` |
| 14 | Reports | `screenshots/14-reports.png` |
| 15 | Settings | `screenshots/15-settings.png` |

---

## Database Design

The application uses a local Room database consisting of eight tables: the seven required tables and an additional `Merchant` table.

### Database Tables

| Table | Main Fields |
|---|---|
| Category | id, name |
| Product | id, name, code, categoryId, buyPrice, sellPrice, quantity, unit, minStock, isActive |
| Customer | id, name, phone, notes, debtBalance, reminderDate |
| Invoice | id, number, dateTime, customerId, subtotal, discount, total, paymentMethod, status |
| InvoiceItem | id, invoiceId, productId, productName, quantity, unitPrice, buyPrice |
| Payment | id, invoiceId, customerId, amount, method, providerName, referenceNo, dateTime, type |
| StockMovement | id, productId, change, reason, dateTime, note |
| Merchant | id, shopName, shopPhone, shopAddress, pinHash, merchantPhone, defaultMinStock, lowStockNotificationsEnabled |

### Database Relationships

| Relationship | Type |
|---|---|
| Category → Product | One-to-Many |
| Product → StockMovement | One-to-Many |
| Product → InvoiceItem | One-to-Many |
| Customer → Invoice | One-to-Many |
| Invoice → InvoiceItem | One-to-Many |
| Invoice → Payment | One-to-Many |
| Customer → Payment | One-to-Many |

### Database Notes

- `Invoice.customerId` can be null for sales without a registered customer.
- `Payment.invoiceId` and `Payment.customerId` can be null depending on the payment type.
- `Merchant` stores the shop information, PIN hash and app settings. It has no relationships with other tables.
- Products are connected to invoices through `InvoiceItem`.
- Multiple payments can be associated with one invoice to support split payments.

### ERD Diagram

The Entity Relationship Diagram is available at:

`Images/ERD.png`

![Database ERD](Images/ERD.png)

---

## Test Build Information

This section will be completed when the test build is ready.

- **Test PIN:** To be added.
- **Sample Data:** Instructions for adding sample data will be added after implementation.
- **Test APK:** To be added.

---

## Build & Run

### Requirements

- Android Studio
- Android SDK
- JDK compatible with Java 11
- Android device or emulator

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/melhenawy-2005/gaza-pos-220230592-220230443.git
   ```

2. Open the project in Android Studio.

3. Allow Gradle to sync and download the required dependencies.

4. Connect an Android device or start an emulator.

5. Click **Run** to build and launch the application.

### Build APK

On Windows:

```bash
gradlew.bat assembleDebug
```

On Linux or macOS:

```bash
./gradlew assembleDebug
```

The generated debug APK will be located at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## Team Responsibilities

The following table describes the planned division of responsibilities. Implementation status will be updated as the features are completed.

| Feature / Task | Responsible Member | Implementation Status |
|---|---|---|
| UI Design & Navigation | Both Members | In Progress |
| Database Design & Room Foundation | Both Members | Completed |
| Dashboard | Both Members | Not Started |
| Products & Categories | Maryam El Henawy | In Progress |
| Stock Management | Maryam El Henawy | Not Started |
| New Sale & Cart | Maryam El Henawy | Not Started |
| Checkout & Payments | Maryam El Henawy | Not Started |
| Invoices & Returns | Maryam El Henawy | Not Started |
| PIN Lock | Alaa Thabet | Not Started |
| Customers & Debts | Alaa Thabet | In Progress |
| Notifications & Reminders | Alaa Thabet | Not Started |
| Reports | Alaa Thabet | Not Started |
| Settings | Alaa Thabet | Not Started |

**Note:** The implementation status must be updated according to the actual completed work. GitHub commit history is used to track contributions from both team members.

---

## Project Submission Phases

| Phase | Deliverables | Deadline |
|---|---|---|
| Phase 1 | ERD, local database, data access code, and a working project build | 28/12/2026 |
| Phase 2 | Main navigation, UI foundation, PIN lock, products, categories, stock management, customers, debts, and sample data | 04/01/2027 |
| Phase 3 | Remaining features, complete README, APK release, and bonus work if attempted | 15/01/2027 |

---

## Bonus Features

The project includes two optional bonus features.

| Bonus | Description | Status |
|---|---|---|
| Bonus A (+5) | Backup and Restore | Not Completed Yet |
| Bonus B (+5) | 5–8 minute demonstration video | Not Completed Yet |

**Demo Video:** To be added if Bonus B is completed.

---

## Release

The final application APK will be attached to a GitHub Release named:

**Release Version:** `v1.0`

[View GitHub Releases](https://github.com/melhenawy-2005/gaza-pos-220230592-220230443/releases)

**Release Status:** Pending.

---

## Project Repository

[GitHub Repository – Gaza POS & Debt Manager](https://github.com/melhenawy-2005/gaza-pos-220230592-220230443)

---

**Gaza POS & Debt Manager**  
*Making daily shop management easier, even offline.*
