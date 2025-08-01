# 📦 Customer Management System

A simple Java-based console application that allows you to manage customers, products, and orders. Customers and products are imported from CSV files, and users can perform basic operations such as placing orders, updating customer data, and more.

---

## 📚 Features

- ✅ Add, update, delete, and search customers  
- 📦 List products and check stock  
- 🧾 Create orders with total pricing and stock validation  
- 📂 Import data from CSV files  
- 🖥️ Console-based user interface

---

## 🛠️ Technologies Used

- Java 11+
- Java Collections (ArrayList)
- File I/O for CSV parsing
- `LocalDateTime` for timestamps
- Console input handling

---

## 📁 Project Structure

| Class               | Description                                                            |
|---------------------|------------------------------------------------------------------------|
| `Customer`          | Represents customer information (name, email, phone, etc.)             |
| `Producten`         | Represents a product (ID, name, price, stock)                          |
| `Bestellingen`      | Manages creation and display of individual orders                      |
| `BestellingItem`    | Represents a single item in an order, including quantity and product   |
| `Order`             | Holds full order details (customer, products, timestamp, total price)  |
| `CustomerManager`   | Handles adding, updating, deleting, and finding customers              |
| `ProductImporter`   | Loads product data from a CSV file                                     |
| `CustomerImporter`  | Loads customer data from a CSV file                                    |
| `ProductViewer`     | Displays products and allows product search                            |
| `Menu`              | Main user menu for navigating options                                  |
| `SystemControl`     | Entry point with the `main` method to launch the program               |

---

## 📂 CSV Format Examples

### `CustomerLijst.csv`

```csv
klantNummer,naam,address,telefoonNummer,e_mail
1,Jan Jansen,Street 1,0612345678,jan@example.com
2,Piet Pietersen,Street 2,0687654321,piet@example.com
```

### `productlist.csv`
```csv
productId,productNaam,prijs,voorraad
101,Laptop,799.99,10
102,Mouse,19.99,50
```

---

🚀 Getting Started
Clone or download the project.
Open it in a Java IDE (e.g., IntelliJ IDEA or Eclipse).
Place your CustomerLijst.csv and productlist.csv files in the correct directory (src/resources/).
Run SystemControl.java.
Use the interactive menu to manage customers and orders.

---

🔧 Future Improvements
GUI support with JavaFX or Swing
Unit testing for logic validation
Persistent storage with a database (e.g., SQLite)
More detailed error handling and validation

---

## 📬 Contact

Created by **Yuzlem**  
GitHub: [yuzlem-sultanoglu](https://github.com/yuzlem-sultanoglu)
