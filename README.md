# Warehouse & Inventory Management (JavaFX + SQL Server)

A desktop application for managing **warehouses, suppliers, products and stock levels**, backed by a SQL Server database. Built with JavaFX and Maven, using a DAO layer over plain JDBC.

Group project at Lund University (autumn 2023), four students, built in about two weeks.

## Features

- **Warehouses:** create and update warehouses, each with a maximum stock capacity
- **Suppliers:** create, update, delete and look up suppliers. Deleting a supplier also removes its products.
- **Products:** create products, add them to a warehouse, filter by category, warehouse or supplier
- **Stock:** update quantities with validation. The stock can't go negative or exceed the warehouse's capacity, and you can list products with low stock (< 50).
- **Database metadata view:** all tables, column names, primary and foreign keys, and the table with the most rows, read live from the database
- Error handling with clear messages for invalid input and database errors

## Architecture

```
se.lu.ics
├── Main.java                  JavaFX entry point
├── main-view.fxml             UI layout (tabs per area)
├── controllers/MainController Handles UI events and validation
├── models/                    Product, Supplier, Warehouse, Stock
└── data/                      DAO layer over JDBC
    ├── ConnectionHandler      Reads config.properties and opens connections
    ├── ProductDAO, SupplierDAO, WarehouseDAO, StockDAO
    └── MetaDAO                Database metadata queries
```

**Tech:** Java 17, JavaFX 17 (FXML), Maven, JDBC (Microsoft SQL Server driver), SQL Server.

## My contribution

I made 155 of the 407 commits, the most in the team. My main areas:

- **Stock logic:** updating stock, capacity checks, low-stock queries and fetching stock per warehouse
- **Supplier CRUD**, including deleting a supplier's products along with it
- Queries for products by warehouse and by supplier
- ID generation, error handling and exceptions, and final cleanup of the code base

Written by hand in 2023, essentially without AI assistance.

## Running it locally

1. Install **JDK 17** and **Maven**.
2. Create a SQL Server database with tables for products, suppliers, warehouses and stock.
3. Copy `src/main/resources/config.properties.example` to `src/main/resources/config.properties` and fill in your server, database, user and password. This file is git-ignored.
4. Build with `mvn compile`, then run `se.lu.ics.Main` from your IDE. VS Code with the Java extensions and IntelliJ both work.
