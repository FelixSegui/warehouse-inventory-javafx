package se.lu.ics.controllers;

import se.lu.ics.data.ConnectionHandler;
import se.lu.ics.data.MetaDAO;
import se.lu.ics.data.ProductDAO;
import se.lu.ics.data.StockDAO;
import se.lu.ics.data.SupplierDAO;
import se.lu.ics.data.WarehouseDAO;
import se.lu.ics.models.Product;
import se.lu.ics.models.Stock;
import se.lu.ics.models.Warehouse;
import se.lu.ics.models.Supplier;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Button;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TableColumn;

public class MainController {

    // Warehouse
    @FXML
    private TableView<Warehouse> warehouseTableView;

    @FXML
    private TableView<Product> warehouseTableViewShowProducts;

    @FXML
    private TableView<Warehouse> tableviewWarehouseId;

    @FXML
    private TableColumn<Warehouse, String> columnWarehouseId;

    @FXML
    private TableColumn<Warehouse, String> columnWarehouseName;

    @FXML
    private TableColumn<Warehouse, Integer> columnWarehouseMaxCapacity;

    @FXML
    private TableColumn<Warehouse, String> columnWarehouseAddress;

    @FXML
    private TableColumn<Warehouse, String> productTableViewProductForWarehouse;

    @FXML
    private TableColumn<Warehouse, String> productTableViewStockForWarehouse;

    @FXML
    private TableColumn<Product, String> warehouseTableColumnProductId;

    @FXML
    private TableColumn<Product, String> warehouseTableColumnProductName;

    @FXML
    private Button warehouseButtonCreate;

    @FXML
    private Button warehouseButtonShowWarehouseStock;

    @FXML
    private ComboBox<String> warehouseComboBoxShowWarehouseStock;

    @FXML
    private TextField warehouseTextfieldName;

    @FXML
    private TextField warehouseTextfieldMaxStock;

    @FXML
    private TextField addressTextField;

    @FXML
    private TextArea displayWarehouse;

    @FXML 
    private Label warehouseLabel;

    // Product
    @FXML
    private TableView<Product> productTableView;

    @FXML
    private TableView<Product> tableviewProductCategory;

    @FXML
    private TextField productTextFieldName;

    @FXML
    private ComboBox<String> productComboBoxCategory;

    @FXML
    private ComboBox<Supplier> productComboBoxSupplier;

    @FXML
    private Button productButtonCreate;

    @FXML
    private Button productButtonDelete;

    @FXML
    private Button buttonUpdate;

    @FXML
    private TableColumn<Product, String> columnProductId;

    @FXML
    private TableColumn<Product, String> columnProductName;

    @FXML
    private TableColumn<Product, String> columnCategory;

    @FXML
    private TableColumn<Product, Supplier> columnproductSupplier;

    @FXML
    private TableColumn<Product, String> columnProductSearchCategoryId;

    @FXML
    private TableColumn<Product, String> columnProductSearchCategoryName;

    @FXML
    private TableColumn<Product, String> columnProductSearchCategorySupplier;

    @FXML
    private ComboBox<String> productComboBoxCategoryShowProduct;

    @FXML
    private TableView<Product> tableviewProductId;

    @FXML
    private TableColumn<Product, String> columnProductSearchIdName;

    @FXML
    private TextArea productInformationById;

    @FXML
    private TextArea textAreaDisplayProductUpdate;

    @FXML
    private TextArea productTextAreaNoP;

    @FXML
    private Label productLabel;

    // Supplier

    @FXML
    private TableView<Supplier> supplierTableView;

    @FXML
    private TableView<Product> supplierTableviewShowByid;

    @FXML
    private Button supplierButtonCreate;

    @FXML
    private Button supplierButtonDelete;

    @FXML
    private Button buttonUpdateSupplier;

    @FXML
    private TextField supplierTextFieldName;

    @FXML
    private TextField supplierTextFieldEmail;

    @FXML
    private TableColumn<Supplier, String> columnSupplierId;

    @FXML
    private TableColumn<Supplier, String> columnSupplierName;

    @FXML
    private TableColumn<Supplier, String> columnSupplierEmail;

    @FXML
    private TableColumn<Product, String> supplierTablecolumnShowProductId;

    @FXML
    private TableColumn<Product, String> supplierTablecolumnShowProductName;

    @FXML
    private Label supplierMessageLabel;

    @FXML
    private Label supplierLabel;

    // Stock
    @FXML
    private TableView<Stock> warehouseProductTableView;

    @FXML
    private TableColumn<Stock, String> columnProductStockId;

    @FXML
    private TableColumn<Stock, String> columnWarehouseStockId;

    @FXML
    private TableColumn<Stock, Integer> columnStockLevel;

    @FXML
    private ComboBox<String> warehouseComboBoxProductId;

    @FXML
    private ComboBox<String> warehouseComboBoxWarehouseId;

    @FXML
    private Button warehouseButtonAddStock;

    @FXML
    private Button buttonUpdateStock;

    @FXML
    private TextField textFieldAddStock;

    @FXML
    private TextArea textAreaDisplayStock;

    @FXML
    private TextArea textAreaDisplayUpdate;

    @FXML
    private Button stockButtonSearchStock;

    @FXML
    private TextArea stockTextAreaDisplayStock;

    @FXML
    private Label stockLabel;

    // Metadata
    @FXML
    private Button buttonMetaDataNamesOfTables;

    @FXML
    private TextArea metaNamesOfAllTables;

    @FXML
    private Button buttonMetaDataButtonNamesOfPrimarykeys;

    @FXML
    private TextArea metaNamesOfAllPrimaryKeys;

    @FXML
    private Button buttonMetaDataNamesOfAllForeignKeys;

    @FXML
    private TextArea metaNamesOfAllForeignKeys;

    @FXML
    private Button buttonMetaDataNamesOfColumnsInProduct;

    @FXML
    private TextArea metaNamesOfAllColumnsInProduct;

    @FXML
    private Button buttonMetaDataHigestColumn;

    @FXML
    private TextArea metaTextFieldHigestNumber;




    // Excel
    @FXML
    private Button excelButtonOpen;

    public void initialize() {

        // Product
        columnProductId.setCellValueFactory(new PropertyValueFactory<>("productId"));
        columnProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        columnCategory.setCellValueFactory(new PropertyValueFactory<>("productCategory"));
        columnproductSupplier.setCellValueFactory(new PropertyValueFactory<>("productSupplier"));
        productTableView.setItems(ProductDAO.getProductList());

        System.out.println(ProductDAO.getProductList());

        productComboBoxSupplier.setItems(SupplierDAO.getSupplierList());
        productTextAreaNoP.setText("Amount of products:" + " " + ProductDAO.getAmountOfProducts());

        // populate comboboxes in Product tab
        ObservableList<String> categories = FXCollections.observableArrayList(
                "Chargers",
                "Laptops",
                "Phone Cases");

        productComboBoxCategory.setItems(categories);

        productComboBoxCategoryShowProduct.setItems(categories);

        // Bind the selected item in the TableView to a property in the controller
        ObjectProperty<Product> selectedProduct = new SimpleObjectProperty<>();

        selectedProduct.addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                productComboBoxCategory.setValue(newValue.getProductCategory());
                productComboBoxSupplier.setValue(newValue.getProductSupplier());
                productTextFieldName.setText(newValue.getProductName());
        
                // Calculate the total stock for the selected product using the StockDAO
                int totalStock = StockDAO.getTotalStockForOneProduct(newValue.getProductId());
        
                productInformationById.setText("Product name: "
                        + newValue.getProductName() + "\n" + "Product category: " + newValue.getProductCategory() + "\n"
                        + "Product supplier: " + newValue.getProductSupplier() + "\n" + "Total stock level: " + totalStock);
        
                // You can bind other properties to additional controls here
            } else {
                // Clear ComboBoxes and other UI elements if nothing is selected
                productComboBoxCategory.setValue(null);
                // Clear other controls as needed
            }
        });
        
        // Bind the TableView's selected item to the selectedProduct property
        productTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            selectedProduct.set(newValue);
        });

        // Supplier
        columnSupplierId.setCellValueFactory(new PropertyValueFactory<>("supplierId"));
        columnSupplierName.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
        columnSupplierEmail.setCellValueFactory(new PropertyValueFactory<>("supplierEmail"));
        supplierTableView.setItems(SupplierDAO.getSupplierList());

        supplierTablecolumnShowProductId.setCellValueFactory(new PropertyValueFactory<>("productId"));
        supplierTablecolumnShowProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        supplierTableviewShowByid.setItems(ProductDAO.getProductList());

        System.out.println(SupplierDAO.getSupplierList());

        // Create an ObjectProperty to track the selected supplier
        ObjectProperty<Supplier> selectedSupplier = new SimpleObjectProperty<>();

        selectedSupplier.addListener((observable, oldSupplier, newSupplier) -> {
            if (newSupplier != null) {
                try {
                    String supplierId = newSupplier.getSupplierId();

                    supplierTextFieldEmail.setText(newSupplier.getSupplierEmail());
                    supplierTextFieldName.setText(newSupplier.getSupplierName());
                    supplierTableviewShowByid.refresh();
                    supplierTableviewShowByid.setItems(ProductDAO.getProductsBySupplierId(supplierId));
                } catch (SQLException e) {
                    // Handle the exception appropriately (e.g., show an error message)
                    e.printStackTrace();
                }
            }
        });

        // Bind the TableView's selected item to the selectedSupplier property
        supplierTableView.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldSupplier, newSupplier) -> {
                    selectedSupplier.set(newSupplier);
                });

        // Warehouse
        columnWarehouseId.setCellValueFactory(new PropertyValueFactory<>("warehouseId"));
        columnWarehouseName.setCellValueFactory(new PropertyValueFactory<>("warehouseName"));
        columnWarehouseMaxCapacity.setCellValueFactory(new PropertyValueFactory<>("warehouseMaxCapacity"));
        columnWarehouseAddress.setCellValueFactory(new PropertyValueFactory<>("warehouseAddress"));
        warehouseTableView.setItems(WarehouseDAO.getWarehouseList());

        warehouseTableColumnProductId.setCellValueFactory(new PropertyValueFactory<>("productId"));
        warehouseTableColumnProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        
        ObjectProperty<Warehouse> selectedWarehouse = new SimpleObjectProperty<>();
        
        selectedWarehouse.addListener((observable, oldWarehouse, newWarehouse) -> {
            if (newWarehouse != null) {
                try {
                    warehouseTextfieldName.setText(newWarehouse.getWarehouseName());

                    System.out.println(newWarehouse.getWarehouseId() + " hej");
                    String warehouseId = newWarehouse.getWarehouseId();
        
                    // Update the TableView for displaying products
                    warehouseTableViewShowProducts.refresh();
                    warehouseTableViewShowProducts.setItems(StockDAO.getProductsByWarehouseId(warehouseId));

                } catch (Exception e) {
                    // Handle the exception appropriately (e.g., show an error message)
                    e.printStackTrace();
                }
            }
        });

        // Bind the TableView's selected item to the selectedWarehouse property
        warehouseTableView.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldWarehouse, newWarehouse) -> {
                    selectedWarehouse.set(newWarehouse);
                });
        
    

        warehouseComboBoxShowWarehouseStock
                .setItems(WarehouseDAO.getWarehouseList().stream().map(Warehouse::getWarehouseId)
                        .collect(Collectors.toCollection(FXCollections::observableArrayList)));

        // populate comboboxes in warehouse tab
        warehouseComboBoxProductId.setItems(ProductDAO.getProductList().stream().map(Product::getProductId)
                .collect(Collectors.toCollection(FXCollections::observableArrayList)));

        warehouseComboBoxWarehouseId.setItems(WarehouseDAO.getWarehouseList().stream().map(Warehouse::getWarehouseId)
                .collect(Collectors.toCollection(FXCollections::observableArrayList)));

        // Stock
        columnProductStockId.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getProduct().getProductId()));
        columnWarehouseStockId.setCellValueFactory(
                cellData -> new SimpleStringProperty(cellData.getValue().getWarehouse().getWarehouseId()));
        columnStockLevel.setCellValueFactory(new PropertyValueFactory<>("stockLevel"));
        warehouseProductTableView.setItems(StockDAO.getStockList());

        System.out.println(StockDAO.getStockList());

    }

    // Buttons in product tab

    // Add product
    @FXML
    public void buttonProductAdd_OnClick() {
        String productName = productTextFieldName.getText();
        String productCategory = productComboBoxCategory.getSelectionModel().getSelectedItem();
        Supplier productSupplier = productComboBoxSupplier.getSelectionModel().getSelectedItem();

        if (productName.isEmpty() || productCategory.isEmpty()) {
            // Display an error message or take appropriate action to inform the user.
            // For example, showing a dialog or setting an error label.
            System.out.println("Please fill in all fields.");
        } else {
            try {
                // Generate a UUID-based product ID
                String productId = ProductDAO.generateProductId();

                // Anropa createProduct-metoden från productDAO-instansen med användarens input
                // och den genererade ID:n
                ProductDAO.createProduct(productId, productName, productCategory, productSupplier);

                // Uppdates the count of product list when a new product is added
                productTextAreaNoP.setText("Amount of products:" + " " + ProductDAO.getAmountOfProducts());

                // uppdates the combo box in stock tab with product id when a new product is
                // added
                warehouseComboBoxProductId.setItems(ProductDAO.getProductList().stream().map(Product::getProductId)
                        .collect(Collectors.toCollection(FXCollections::observableArrayList)));
            } catch (Exception e) {
                // Hantera andra undantag som kan uppstå
                e.printStackTrace(); // Du kan ersätta detta med korrekt felhantering.
            }
            productTableView.refresh();
            ProductDAO.updateProductListFromDB();
        }
    }

    // Delete product
    @FXML
    private void productButtonDelete_OnClick() {

        Product selectedProduct = productTableView.getSelectionModel().getSelectedItem();

        // Check if a product is selected
        if (selectedProduct != null) {

            String productId = selectedProduct.getProductId();
            ProductDAO.deleteProduct(productId); // Call the deleteProduct method in ProductDAO
            ProductDAO.updateProductListFromDB();
            productTableView.setItems(ProductDAO.getProductList());
            // Uppdates the count of product list when a new product is added
            productTextAreaNoP.setText("Amount of products:" + " " + ProductDAO.getAmountOfProducts());
        }
        StockDAO.updateProductAndWarehouseListsFromDB();
        warehouseProductTableView.setItems(StockDAO.getStockList());

    }

    // Display product using category
    @FXML
    public void productButtonSearchCategory_OnClick() {
        try {
            String productCategory = productComboBoxCategoryShowProduct.getValue();

            if (productCategory != null) {
                ObservableList<Product> products = ProductDAO.getProductsByCategory(productCategory);

                // tableviewProductCategory.setItems(products);

                columnProductSearchCategoryId.setCellValueFactory(new PropertyValueFactory<>("productId"));
                columnProductSearchCategoryName.setCellValueFactory(new PropertyValueFactory<>("productName"));
                columnProductSearchCategorySupplier.setCellValueFactory(new PropertyValueFactory<>("supplierId"));

                tableviewProductCategory.setItems(ProductDAO.getProductsByCategory(productCategory));

            } else {
                // Display an error message in the label or somewhere else
                productInformationById.setText("Please select a product Category.");
            }
        } catch (SQLException e) {
            // Handle the SQLException here, such as logging or displaying an error message.
            e.printStackTrace(); // You can replace this with appropriate error handling.
        }

    }

    // Update product
    public void buttonUpdateProduct_OnClick() {
        try {
            Product selectedProduct = productTableView.getSelectionModel().getSelectedItem();

            if (selectedProduct != null) {
                String productId = selectedProduct.getProductId();
                String newProductName = productTextFieldName.getText();
                String newProductCategory = productComboBoxCategory.getSelectionModel().getSelectedItem();
                Supplier newProductSupplier = productComboBoxSupplier.getSelectionModel().getSelectedItem();

                if (newProductName == null || newProductName.isEmpty() ||
                        newProductCategory.isEmpty() || newProductSupplier == null) {
                    textAreaDisplayProductUpdate.setText("Please fill in all fields.");
                } else {
                    // Update the selected product with the new values
                    ProductDAO.updateProduct(selectedProduct, newProductName, newProductCategory, newProductSupplier);
                    textAreaDisplayProductUpdate.setText("Product with ID " + productId + " has been updated.");
                    // Refresh the data in the table view to reflect the changes
                    ProductDAO.updateProductListFromDB();
                    productTableView.refresh();
                }
            } else {
                textAreaDisplayProductUpdate.setText("Please select a product from the table.");
            }
        } catch (Exception e) {
            textAreaDisplayProductUpdate.setText("Error: " + e.getMessage()); // Display an error message
            e.printStackTrace(); // Log the exception
        }
    }

    // Buttons in warehouse tab

    // Add warehouse
    @FXML
    public void buttonWarehouseAdd_OnClick() {
        String warehouseName = warehouseTextfieldName.getText();
        String warehouseMaxCapacityStr = warehouseTextfieldMaxStock.getText();
        String address = addressTextField.getText(); // Assuming you have an addressTextField for user input.

        // Check if any of the fields are empty
        if (warehouseName.isEmpty() || warehouseMaxCapacityStr.isEmpty() || address.isEmpty()) {
            // Display an error message or take appropriate action to inform the user.
            // For example, showing a dialog or setting an error label.
            System.out.println("Please fill in all fields.");
            // chech if warehouse exceed capacity
        } else if (Integer.parseInt(warehouseMaxCapacityStr) < 0) {
            System.out.println("Warehouse capacity can not be negative.");
            
        
        } else {
            try {
                // Generate a UUID-based product ID
                String warehouseId = WarehouseDAO.generateWarehouseId();
                int warehouseMaxCapacity = Integer.parseInt(warehouseMaxCapacityStr);
                // Call the createWarehouse method with the address parameter
                WarehouseDAO.createWarehouse(warehouseId, warehouseName, warehouseMaxCapacity, address);
                // Uppdates the combobox in stock with warehouse id when a new warehouse is
                // added
                warehouseComboBoxWarehouseId
                        .setItems(WarehouseDAO.getWarehouseList().stream().map(Warehouse::getWarehouseId)
                                .collect(Collectors.toCollection(FXCollections::observableArrayList)));
                // Display a success message to the user
                displayWarehouse.setText("Warehouse created successfully.");

            } catch (Exception e) {
                // Handle other exceptions that may occur
                displayWarehouse.setText("Error: " + e.getMessage());
            }
            warehouseTableView.refresh();
            WarehouseDAO.updateWarehouseListFromDB();
        }
    }

    // Display stock and product using warehouse id

    // Buttons in supplier tab

    // Add supplier
    @FXML
    public void buttonSupplierAdd_OnClick() {
        String supplierName = supplierTextFieldName.getText();
        String supplierEmail = supplierTextFieldEmail.getText(); // Add email field

        if (supplierName.isEmpty() || supplierEmail.isEmpty()) {
            // Display an error message in the label if either name or email is empty
            supplierMessageLabel.setText("Please enter the supplier's name and email.");
        } else {
            try {
                // Generate a supplier ID (You can use a similar method as for products)
                String supplierId = SupplierDAO.generateSupplierId();

                // Call the createSupplier method from the SupplierDAO instance with user input
                // and the generated ID
                SupplierDAO.createSupplier(supplierId, supplierName, supplierEmail); // Include email

                // Optionally, refresh a table or list of suppliers if you have one
                supplierTableView.refresh();

                // Optionally, update the supplier list from the database
                SupplierDAO.updateSupplierListFromDB();

                // Set a success message in the label
                supplierMessageLabel.setText(supplierName + " has been added.");
            } catch (Exception e) {
                // Handle other exceptions that may occur
                supplierMessageLabel.setText("An error occurred: " + e.getMessage());
            }
        }
    }

    // Delete Supplier
    @FXML
    private void supplierButtonDelete_OnClick() {

        Supplier selectedSupplier = supplierTableView.getSelectionModel().getSelectedItem();

        // Check if a product is selected
        if (selectedSupplier != null) {

            String supplierId = selectedSupplier.getSupplierId();
            SupplierDAO.deleteSupplier(supplierId); // Call the deleteProduct method in ProductDAO
            SupplierDAO.updateSupplierListFromDB();
            supplierTableView.setItems(SupplierDAO.getSupplierList());
        }
        ProductDAO.updateProductListFromDB();
        productTableView.setItems(ProductDAO.getProductList());
        StockDAO.updateProductAndWarehouseListsFromDB();
        warehouseProductTableView.setItems(StockDAO.getStockList());

    }

    // Update Supplier
    public void buttonUpdateSupplier_OnClick() {
        try {
            Supplier selectedSupplier = supplierTableView.getSelectionModel().getSelectedItem();

            if (selectedSupplier != null) {
                String supplierId = selectedSupplier.getSupplierId();
                String newSupplierName = supplierTextFieldName.getText();
                String newSupplierEmail = supplierTextFieldEmail.getText();

                if (newSupplierName == null || newSupplierName.isEmpty() ||
                        newSupplierEmail.isEmpty()) {
                    supplierMessageLabel.setText("Please fill in all fields.");
                } else {
                    // Update the selected supplier with the new values
                    SupplierDAO.updateSupplier(selectedSupplier, newSupplierName, newSupplierEmail);
                    supplierMessageLabel.setText("Supplier with ID " + supplierId + " has been updated.");
                    // Refresh the data in the table view to reflect the changes
                    SupplierDAO.updateSupplierListFromDB();
                    supplierTableView.refresh();
                }
            } else {
                supplierMessageLabel.setText("Please select a supplier from the table.");
            }
        } catch (Exception e) {
            supplierMessageLabel.setText("Error: " + e.getMessage()); // Display an error message
            e.printStackTrace(); // Log the exception
        }
    }

    // Buttons stock tab

    // Add stock
    @FXML
    public void buttonAddStock_OnClick() {

        String productId = warehouseComboBoxProductId.getValue(); // Get the selected product ID
        String warehouseId = warehouseComboBoxWarehouseId.getValue();
        String stockLevelString = textFieldAddStock.getText();

        try {

            if (productId == null || warehouseId == null || textFieldAddStock.getText() == null) {

                textAreaDisplayStock.setText("Please fill in all fields.");

            } else {

                int stockLevel = Integer.parseInt(stockLevelString);

                // Get the corresponding Warehouse object from the selected product ID
                Warehouse warehouse = WarehouseDAO.getWarehouseById(warehouseId);

                // Get the corresponding Product object from the selected product ID
                Product product = ProductDAO.getProductNameById(productId);

                // Check if stock level is exceeding max capacity
                int totalStockInWarehouse = 0;
                for (Stock stockInWarehouse : StockDAO.getStockList()) {
                    if (stockInWarehouse.getWarehouse().getWarehouseId().equals(warehouseId)) {
                        totalStockInWarehouse += stockInWarehouse.getStockLevel();
                    }
                }
                if (stockLevel + totalStockInWarehouse > warehouse.getWarehouseMaxCapacity()) {
                    throw new IllegalArgumentException("Total stock level in the warehouse would exceed capacity.");
                }

                // Call the createStock method with the Product and Warehouse objects and other
                // parameters
                StockDAO.createStock(product, warehouse, stockLevel);

                stockTextAreaDisplayStock.setText("Product with ID " + productId + "has been added to warehouse with ID "
                        + warehouseId + " with stock level " + stockLevel);
            }
            StockDAO.updateProductAndWarehouseListsFromDB();

        } catch (NumberFormatException e) {
            textAreaDisplayStock.setText("Invalid stock level. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            textAreaDisplayStock.setText("Error: " + e.getMessage());
        } catch (Exception ex) {
            textAreaDisplayStock.setText("Error adding stock: " + ex.getMessage());
        }
    }

    @FXML
    public void buttonUpdateStock_OnClick() {
        try {
            String productId = columnProductStockId
                    .getCellData(warehouseProductTableView.getSelectionModel().getSelectedItem());
            String warehouseId = columnWarehouseStockId
                    .getCellData(warehouseProductTableView.getSelectionModel().getSelectedItem());
            String stockLevelString = textFieldAddStock.getText();

            if (productId == null || warehouseId == null || textFieldAddStock.getText() == null) {
                textAreaDisplayUpdate.setText("Please fill in all fields.");
            } else {

                int stockLevel = Integer.parseInt(stockLevelString);

                // Get the corresponding Warehouse object from the selected product ID
                Warehouse warehouse = WarehouseDAO.getWarehouseById(warehouseId);

                // Get the corresponding Product object from the selected product ID
                Product product = ProductDAO.getProductNameById(productId);
                if (stockLevel < 0) {
                    throw new IllegalArgumentException("Stock level cannot be negative.");
                }
                if (stockLevel > warehouse.getWarehouseMaxCapacity()) {
                    throw new IllegalArgumentException("Stock level cannot exceed warehouse capacity.");
                }

                // Check if stock level is exceeding max capacity
                int totalStockInWarehouse = 0;
                for (Stock stockInWarehouse : StockDAO.getStockList()) {
                    if (stockInWarehouse.getWarehouse().getWarehouseId().equals(warehouseId)) {
                        totalStockInWarehouse += stockInWarehouse.getStockLevel();
                    }
                }
                if (stockLevel + totalStockInWarehouse > warehouse.getWarehouseMaxCapacity()) {
                    throw new IllegalArgumentException("Total stock level in the warehouse would exceed capacity.");
                }
                // Call the createStock method with the Product and Warehouse objects and other
                // parameters
                StockDAO.updateStock(product, warehouse, stockLevel);

                textAreaDisplayUpdate.setText("Product with ID " + productId + "has been updated to warehouse with ID "
                        + warehouseId + " with stock level " + stockLevel);
            }
            StockDAO.updateProductAndWarehouseListsFromDB();
            warehouseProductTableView.setItems(StockDAO.getStockList());

        } catch (IllegalArgumentException e) {
            textAreaDisplayUpdate.setText("Error: " + e.getMessage());
        } catch (Exception ex) {
            textAreaDisplayUpdate.setText("An error occurred while updating the product: " + ex.getMessage());
        }

    }

    // Search for stock
    @FXML
    private void stockButtonSearchStock_OnClick(ActionEvent event) {
        // Assuming you have an established database connection
        // Create a WarehouseDAO instance and fetch table names
        List<String> tableNames = ProductDAO.getProductsBelow50();

        // Display the SQL query result in the TextArea
        stockTextAreaDisplayStock.clear();
        for (String tableName : tableNames) {
            stockTextAreaDisplayStock.appendText(tableName + "\n");
        }
    }

    // Buttons for Metadata tab
    @FXML
    private void buttonMetaDataNamesOfTables_OnClick(ActionEvent event) {
        // Assuming you have an established database connection
        // Create a WarehouseDAO instance and fetch table names
        List<String> tableNames = MetaDAO.getTableNamesFromInformationSchema();

        // Display the SQL query result in the TextArea
        metaNamesOfAllTables.clear();
        for (String tableName : tableNames) {
            metaNamesOfAllTables.appendText(tableName + "\n");
        }
    }

    @FXML
    private void buttonMetaDataButtonNamesOfPrimarykeys_OnClick(ActionEvent event) {
        // Assuming you have an established database connection
        // Create a WarehouseDAO instance and fetch table names
        List<String> tableNames = MetaDAO.getPrimaryKeysFromInformationSchema();

        // Display the SQL query result in the TextArea
        metaNamesOfAllPrimaryKeys.clear();
        for (String tableName : tableNames) {
            metaNamesOfAllPrimaryKeys.appendText(tableName + "\n");
        }
    }

    @FXML
    private void buttonMetaDataNamesOfAllForeignKeys_OnClick(ActionEvent event) {
        // Assuming you have an established database connection
        // Create a WarehouseDAO instance and fetch table names
        List<String> tableNames = MetaDAO.getForeignKeysFromInformationSchema();

        // Display the SQL query result in the TextArea
        metaNamesOfAllForeignKeys.clear();
        for (String tableName : tableNames) {
            metaNamesOfAllForeignKeys.appendText(tableName + "\n");
        }
    }

    @FXML
    private void buttonMetaDataNamesOfColumnsInProduct_OnClick(ActionEvent event) {
        // Assuming you have an established database connection
        // Create a WarehouseDAO instance and fetch table names
        List<String> tableNames = MetaDAO.getColumnNamesForProduct();

        // Display the SQL query result in the TextArea
        metaNamesOfAllColumnsInProduct.clear();
        for (String tableName : tableNames) {
            metaNamesOfAllColumnsInProduct.appendText(tableName + "\n");
        }
    }

    @FXML
    private void buttonMetaDataHigestColumn_OnClick(ActionEvent event) {
        // Assuming you have an established database connection
        // Create a WarehouseDAO instance and fetch table names
        List<String> tableNames = MetaDAO.getColumnNamesForHighest();

        // Display the SQL query result in the TextArea
        metaTextFieldHigestNumber.clear();
        for (String tableName : tableNames) {
            metaTextFieldHigestNumber.appendText(tableName + "\n");
        }
    }
}
