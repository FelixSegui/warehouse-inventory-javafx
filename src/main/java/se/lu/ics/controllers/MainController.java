package se.lu.ics.controllers;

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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Button;

import java.sql.SQLException;
import java.util.List;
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
    private TableView<Stock> warehouseTableViewShowProducts;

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
    private TableColumn<Stock, String> warehouseTableColumnStock;

    @FXML
    private Button warehouseButtonCreate;

    @FXML
    private Button warehouseButtonShowWarehouseStock;

    @FXML
    private TextField warehouseTextfieldName;

    @FXML
    private TextField warehouseTextfieldMaxStock;

    @FXML
    private TextField addressTextField;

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
    private ComboBox<String> productComboBoxProductId;

    @FXML
    private Button productButtonShowId;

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
    private Button supplierButtonShowId;

    @FXML
    private ComboBox<String> supplierComboBoxSupplierId;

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
    private TextArea textAreaSupplierId;

    @FXML
    private Label supplierMessageLabel;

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

    public void initialize() {

        // Product

        // Create category combobox in Product tab
        ObservableList<String> categories = FXCollections.observableArrayList(
                "Chargers",
                "Laptops",
                "Phone Cases");

        // Populate tables in product tab
        columnProductId.setCellValueFactory(new PropertyValueFactory<>("productId"));
        columnProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        columnCategory.setCellValueFactory(new PropertyValueFactory<>("productCategory"));
        columnproductSupplier.setCellValueFactory(new PropertyValueFactory<>("productSupplier"));
        productTableView.setItems(ProductDAO.getProductList());

        // Populate comboboxes in product tab
        productComboBoxSupplier.setItems(SupplierDAO.getSupplierList());

        productTextAreaNoP.setText("Amount of products:" + " " + ProductDAO.getAmountOfProducts());

        productComboBoxCategory.setItems(categories);

        productComboBoxCategoryShowProduct.setItems(categories);

        productComboBoxProductId.setItems(ProductDAO.getProductList().stream().map(Product::getProductId)
                .collect(Collectors.toCollection(FXCollections::observableArrayList)));

        supplierComboBoxSupplierId.setItems(SupplierDAO.getSupplierList().stream().map(Supplier::getSupplierId)
                .collect(Collectors.toCollection(FXCollections::observableArrayList)));

        // Adding listener to the product tableview
        ObjectProperty<Product> selectedProduct = new SimpleObjectProperty<>();

        selectedProduct.addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                productComboBoxCategory.setValue(newValue.getProductCategory());
                productComboBoxSupplier.setValue(newValue.getProductSupplier());

                productTextFieldName.setText(newValue.getProductName());
                textAreaDisplayProductUpdate.clear();

                // Calculate the total stock for the selected product using the StockDAO
                int totalStock = StockDAO.getTotalStockForOneProduct(newValue.getProductId());

                productInformationById.setText("Product name: "
                        + newValue.getProductName() + "\n" + "Product category: " + newValue.getProductCategory() + "\n"
                        + "Product supplier: " + newValue.getProductSupplier() + "\n" + "Total stock level: "
                        + totalStock);

            } else {
                // Clear ComboBoxes and other UI elements if nothing is selected
                productComboBoxCategory.setValue(null);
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

        warehouseTableColumnProductId.setCellValueFactory(cellData -> {
            Object value = cellData.getValue();
            if (value instanceof Stock) {
                Stock stock = (Stock) value;
                return new SimpleStringProperty(stock.getProduct().getProductId());
            } else {
                // Log or print the class of the value to debug the issue
                System.err.println("Unexpected value class: " + value.getClass().getSimpleName());
                return new SimpleStringProperty(""); // Return empty string if it's not a Stock object
            }
        });

        warehouseTableColumnProductName.setCellValueFactory(cellData -> {
            Object value = cellData.getValue();
            if (value instanceof Stock) {
                Stock stock = (Stock) value;
                return new SimpleStringProperty(stock.getProduct().getProductName());
            } else {
                // Log or print the class of the value to debug the issue
                System.err.println("Unexpected value class: " + value.getClass().getSimpleName());
                return new SimpleStringProperty(""); // Return empty string if it's not a Stock object
            }
        });

        warehouseTableColumnStock.setCellValueFactory(new PropertyValueFactory<>("stockLevel"));

        ObjectProperty<Warehouse> selectedWarehouse = new SimpleObjectProperty<>();

        selectedWarehouse.addListener((observable, oldWarehouse, newWarehouse) -> {
            if (newWarehouse != null) {
                try {
                    warehouseTextfieldName.setText(newWarehouse.getWarehouseName());
                    addressTextField.setText(newWarehouse.getWarehouseAddress());
                    warehouseTextfieldMaxStock.setText(String.valueOf(newWarehouse.getWarehouseMaxCapacity()));

                    String warehouseId = newWarehouse.getWarehouseId();

                    // Update the TableView for displaying products
                    warehouseTableViewShowProducts.refresh();
                    warehouseTableViewShowProducts.setItems(StockDAO.getStocksByWarehouseId(warehouseId));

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

            productLabel.setText("Please fill in all fields.");

        } else {
            try {
                // Generate a UUID-based product ID
                String productId = ProductDAO.generateProductId();

                ProductDAO.createProduct(productId, productName, productCategory, productSupplier);

                // Uppdates the count of product list when a new product is added
                productTextAreaNoP.setText("Amount of products:" + " " + ProductDAO.getAmountOfProducts());

                warehouseComboBoxProductId.setItems(ProductDAO.getProductList().stream().map(Product::getProductId)
                        .collect(Collectors.toCollection(FXCollections::observableArrayList)));
            } catch (SQLException e) {

                if (e.getErrorCode() == 0) {
                    productLabel.setText("No connection to database, check internet connection");
                } else {
                    productLabel.setText("Error: " + e.getMessage());
                }

            }

            catch (Exception e) {
                e.printStackTrace();
            }
            productTableView.refresh();
            ProductDAO.updateProductListFromDB();
        }
    }

    // Delete product
    @FXML
    private void productButtonDelete_OnClick() {
        Product selectedProduct = productTableView.getSelectionModel().getSelectedItem();

        if (selectedProduct != null) {
            try {
                String productId = selectedProduct.getProductId();
                ProductDAO.deleteProduct(productId);
                ProductDAO.updateProductListFromDB();
                productTableView.setItems(ProductDAO.getProductList());
                // Updates the count of product list when a new product is added
                productTextAreaNoP.setText("Amount of products:" + " " + ProductDAO.getAmountOfProducts());
                textAreaDisplayProductUpdate.setText(productId + " has been deleted.");
            } catch (SQLException e) {
                if (e.getErrorCode() == 0) {
                    productLabel.setText("No connection to database, check internet connection");
                } else {
                    productLabel.setText("Error: " + e.getMessage());
                }
            }
        } else {
            textAreaDisplayProductUpdate.setText("Please select a product from the table.");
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

                // tableviewProductCategory.setItems(products);

                columnProductSearchCategoryId.setCellValueFactory(new PropertyValueFactory<>("productId"));
                columnProductSearchCategoryName.setCellValueFactory(new PropertyValueFactory<>("productName"));
                columnProductSearchCategorySupplier.setCellValueFactory(new PropertyValueFactory<>("supplierId"));

                tableviewProductCategory.setItems(ProductDAO.getProductsByCategory(productCategory));

            } else {
                productInformationById.setText("Please select a product Category.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    @FXML
    public void buttonProductId_OnClick() {
        try {
            String productId = productComboBoxProductId.getValue();
            if (productId != null) {
                Product product = ProductDAO.getProductNameById(productId);
                productInformationById.setText("Product ID: " + productId + "\n" + "Product name: "
                        + product.getProductName() + "\n" + "Product category: " + product.getProductCategory() + "\n"
                        + "Product supplier: " + product.getProductSupplier());
            } else {
                // Display an error message in the label or somewhere else
                productInformationById.setText("Please select a product ID.");
            }
        } catch (SQLException e) {

            if (e.getErrorCode() == 0) {
                productLabel.setText("No connection to database, check internet connection");
            } else {
                productLabel.setText("Error: " + e.getMessage());
            }

        }

        catch (Exception e) {
            e.printStackTrace();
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
                    ProductDAO.updateProductListFromDB();
                    productTableView.refresh();
                }

            } else {
                textAreaDisplayProductUpdate.setText("Please select a product from the table.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                productLabel.setText("No connection to database, check internet connection");
            } else {
                productLabel.setText("Error: " + e.getMessage());
            }
        } catch (Exception e) {
            textAreaDisplayProductUpdate.setText("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Buttons in warehouse tab

    // Add warehouse
    @FXML
    public void buttonWarehouseAdd_OnClick() {
        String warehouseName = warehouseTextfieldName.getText();
        String warehouseMaxCapacityStr = warehouseTextfieldMaxStock.getText();
        String address = addressTextField.getText();

        // Check if any of the fields are empty
        if (warehouseName.isEmpty() || warehouseMaxCapacityStr.isEmpty() || address.isEmpty()) {
            warehouseLabel.setText("Please fill in all fields.");
        } else if (Integer.parseInt(warehouseMaxCapacityStr) < 0) { // Check if warehouse exceeds capacity
            warehouseLabel.setText("Warehouse capacity can not be negative.");
        } else {
            try {
                // Generate a UUID-based product ID
                String warehouseId = WarehouseDAO.generateWarehouseId();
                int warehouseMaxCapacity = Integer.parseInt(warehouseMaxCapacityStr);

                // Call the createWarehouse method with the address parameter
                WarehouseDAO.createWarehouse(warehouseId, warehouseName, warehouseMaxCapacity, address);
                warehouseComboBoxWarehouseId
                        .setItems(WarehouseDAO.getWarehouseList().stream().map(Warehouse::getWarehouseId)
                                .collect(Collectors.toCollection(FXCollections::observableArrayList)));
                warehouseLabel.setText("Warehouse created successfully.");
            } catch (SQLException e) {
                if (e.getErrorCode() == 0) {
                    warehouseLabel.setText("No connection to database, check internet connection");
                } else {
                    warehouseLabel.setText("Error: " + e.getMessage());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Buttons in supplier tab

    // Add supplier
    @FXML
    public void buttonSupplierAdd_OnClick() {
        String supplierName = supplierTextFieldName.getText();
        String supplierEmail = supplierTextFieldEmail.getText();

        if (supplierName.isEmpty() || supplierEmail.isEmpty()) {
            supplierMessageLabel.setText("Please enter the supplier's name and email.");
        } else {
            try {
                String supplierId = SupplierDAO.generateSupplierId();

                SupplierDAO.createSupplier(supplierId, supplierName, supplierEmail); // Include email

                supplierTableView.refresh();

                SupplierDAO.updateSupplierListFromDB();

                supplierMessageLabel.setText(supplierName + " has been added.");
            } catch (SQLException e) {
                if (e.getErrorCode() == 0) {
                    supplierMessageLabel.setText("No connection to database, check internet connection");
                } else {
                    supplierMessageLabel.setText("Error: " + e.getMessage());
                }
            }

            catch (Exception e) {
                supplierMessageLabel.setText("An error occurred, contact it: " + e.getMessage());
            }
        }
    }

    // Delete Supplier
    @FXML
    private void supplierButtonDelete_OnClick() {
        try {
            Supplier selectedSupplier = supplierTableView.getSelectionModel().getSelectedItem();

            // Check if a product is selected
            if (selectedSupplier != null) {
                String supplierId = selectedSupplier.getSupplierId();
                SupplierDAO.deleteSupplier(supplierId);
                SupplierDAO.updateSupplierListFromDB();
                supplierTableView.setItems(SupplierDAO.getSupplierList());
            } else {
                supplierMessageLabel.setText("Please select a supplier from the table.");
            }

            ProductDAO.updateProductListFromDB();
            productTableView.setItems(ProductDAO.getProductList());
            StockDAO.updateProductAndWarehouseListsFromDB();
            warehouseProductTableView.setItems(StockDAO.getStockList());
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                supplierMessageLabel.setText("No connection to database, check internet connection");
            } else {
                supplierMessageLabel.setText("Error: " + e.getMessage());
            }
        } catch (Exception e) {
            supplierMessageLabel.setText("Error: " + e.getMessage());
            e.printStackTrace(); // Consider replacing this with logging or a more user-friendly error message.
        }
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
                    SupplierDAO.updateSupplier(selectedSupplier, newSupplierName, newSupplierEmail);
                    supplierMessageLabel.setText("Supplier with ID " + supplierId + " has been updated.");

                    SupplierDAO.updateSupplierListFromDB();
                    supplierTableView.refresh();
                }
            } else {
                supplierMessageLabel.setText("Please select a supplier from the table.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                supplierMessageLabel.setText("No connection to database, check internet connection");
            } else {
                supplierMessageLabel.setText("Error: " + e.getMessage());
            }
        } catch (Exception e) {
            supplierMessageLabel.setText("Error: " + e.getMessage());
            e.printStackTrace(); // Consider replacing this with logging or a more user-friendly error message.
        }

    }

    public void buttonSupplierId_OnClick() {
        try {
            String supplierId = supplierComboBoxSupplierId.getValue();
            if (supplierId != null) {
                Supplier supplier = SupplierDAO.getSupplierById(supplierId);
                textAreaSupplierId.setText("Supplier ID: " + supplierId + "\n" + "Supplier name: "
                        + supplier.getSupplierName() + "\n" + "Supplier Email: " + supplier.getSupplierEmail());
            } else {
                // Display an error message in the label or somewhere else
                textAreaSupplierId.setText("Please select a supplier ID.");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                supplierMessageLabel.setText("No connection to database, check internet connection");
            } else {
                supplierMessageLabel.setText("Error: " + e.getMessage());
            }
        } catch (Exception e) {
            supplierMessageLabel.setText("Error: " + e.getMessage());
            e.printStackTrace(); // Consider replacing this with logging or a more user-friendly error message.
        }
    }
    // Buttons stock tab

    // Add stock
    @FXML
    public void buttonAddStock_OnClick() {
        try {
            String productId = warehouseComboBoxProductId.getValue();
            String warehouseId = warehouseComboBoxWarehouseId.getValue();
            String stockLevelString = textFieldAddStock.getText();

            if (productId != null && warehouseId != null && stockLevelString != null) {
                if (productId.isEmpty() || warehouseId.isEmpty() || stockLevelString.isEmpty()) {
                    stockTextAreaDisplayStock.setText("Please fill in all fields and comboboxes.");
                } else {
                    int stockLevel = Integer.parseInt(stockLevelString);

                    Warehouse warehouse = WarehouseDAO.getWarehouseById(warehouseId);
                    Product product = ProductDAO.getProductNameById(productId);

                    int totalStockInWarehouse = 0;
                    for (Stock stockInWarehouse : StockDAO.getStockList()) {
                        if (stockInWarehouse.getWarehouse().getWarehouseId().equals(warehouseId)) {
                            totalStockInWarehouse += stockInWarehouse.getStockLevel();
                        }
                    }

                    if (stockLevel + totalStockInWarehouse > warehouse.getWarehouseMaxCapacity()) {
                        throw new IllegalArgumentException("Total stock level in the warehouse would exceed capacity.");
                    }

                    StockDAO.createStock(product, warehouse, stockLevel);

                    stockTextAreaDisplayStock.setText("Product with ID " + productId +
                            " has been added to warehouse with ID " + warehouseId +
                            " with stock level " + stockLevel);

                    StockDAO.updateProductAndWarehouseListsFromDB();
                }
            } else {
                stockTextAreaDisplayStock.setText("Please select a Product, Warehouse, and enter a Stock Level.");
            }
        } catch (NumberFormatException e) {
            stockTextAreaDisplayStock.setText("Invalid stock level. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            stockTextAreaDisplayStock.setText("Error: " + e.getMessage());
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                stockTextAreaDisplayStock.setText("No connection to the database, check the internet connection");
            } else {
                stockTextAreaDisplayStock.setText("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            stockTextAreaDisplayStock.setText("Error adding stock: " + ex.getMessage());
            ex.printStackTrace(); // Consider replacing this with logging or a more user-friendly error message.
        }
    }

    @FXML
    public void buttonUpdateStock_OnClick() {
        try {

            Stock selectedStock = warehouseProductTableView.getSelectionModel().getSelectedItem();
            if (selectedStock != null) {

                String productId = columnProductStockId
                        .getCellData(warehouseProductTableView.getSelectionModel().getSelectedItem());
                String warehouseId = columnWarehouseStockId
                        .getCellData(warehouseProductTableView.getSelectionModel().getSelectedItem());
                String stockLevelString = textFieldAddStock.getText();

                if (productId == null || warehouseId == null || textFieldAddStock.getText() == null) {
                    textAreaDisplayUpdate.setText("Please fill in all fields.");
                }

                else if (Integer.parseInt(stockLevelString) < 0) {
                    throw new IllegalArgumentException("Stock level cannot be negative.");
                }

                else {

                    int stockLevel = Integer.parseInt(stockLevelString);

                    Warehouse warehouse = WarehouseDAO.getWarehouseById(warehouseId);

                    Product product = ProductDAO.getProductNameById(productId);
                    if (stockLevel < 0) {
                        throw new IllegalArgumentException("Stock level cannot be negative.");
                    }
                    if (stockLevel > warehouse.getWarehouseMaxCapacity()) {
                        throw new IllegalArgumentException("Stock level cannot exceed warehouse capacity.");
                    }

                    int totalStockInWarehouse = 0;
                    for (Stock stockInWarehouse : StockDAO.getStockList()) {
                        if (stockInWarehouse.getWarehouse().getWarehouseId().equals(warehouseId)) {
                            totalStockInWarehouse += stockInWarehouse.getStockLevel();
                        }
                    }
                    if (stockLevel + totalStockInWarehouse > warehouse.getWarehouseMaxCapacity()) {
                        throw new IllegalArgumentException("Total stock level in the warehouse would exceed capacity.");
                    }

                    StockDAO.updateStock(product, warehouse, stockLevel);

                    textAreaDisplayUpdate
                            .setText("Product with ID " + productId + "has been updated to warehouse with ID "
                                    + warehouseId + " with stock level " + stockLevel);
                }
                StockDAO.updateProductAndWarehouseListsFromDB();
                warehouseProductTableView.setItems(StockDAO.getStockList());

            } else {
                textAreaDisplayUpdate.setText("Please select a Stock from the table.");
            }
        } catch (NumberFormatException e) {
            textAreaDisplayUpdate.setText("Invalid stock level. Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            textAreaDisplayUpdate.setText("Error: " + e.getMessage());
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                textAreaDisplayUpdate.setText("No connection to the database, check the internet connection");
            } else {
                textAreaDisplayUpdate.setText("Error: " + e.getMessage());
            }
        } catch (Exception ex) {
            textAreaDisplayUpdate.setText("An error occurred while updating the product: " + ex.getMessage());
        }
    }

    // Search for stock
    @FXML
    private void stockButtonSearchStock_OnClick(ActionEvent event) {
        try {
            List<String> tableNames = ProductDAO.getProductsBelow50();

            // Display the SQL query result in the TextArea
            stockTextAreaDisplayStock.clear();
            for (String tableName : tableNames) {
                stockTextAreaDisplayStock.appendText(tableName + "\n");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                textAreaDisplayUpdate.setText("No connection to the database, check the internet connection");
            } else {
                textAreaDisplayUpdate.setText("Error: " + e.getMessage());
            }
        }
    }

    // Buttons for Metadata tab
    @FXML
    private void buttonMetaDataNamesOfTables_OnClick(ActionEvent event) {
        try {

            List<String> tableNames = MetaDAO.getTableNamesFromInformationSchema();

            metaNamesOfAllTables.clear();
            for (String tableName : tableNames) {
                metaNamesOfAllTables.appendText(tableName + "\n");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                metaNamesOfAllTables.setText("No connection to the database, check the internet connection");
            } else {
                metaNamesOfAllTables.setText("Error: " + e.getMessage());
            }
        }
    }

    @FXML
    private void buttonMetaDataButtonNamesOfPrimarykeys_OnClick(ActionEvent event) {
        try {

        List<String> tableNames = MetaDAO.getPrimaryKeysFromInformationSchema();

        metaNamesOfAllPrimaryKeys.clear();
        for (String tableName : tableNames) {
            metaNamesOfAllPrimaryKeys.appendText(tableName + "\n");
        }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                metaNamesOfAllPrimaryKeys.setText("No connection to the database, check the internet connection");
            } else {
                metaNamesOfAllPrimaryKeys.setText("Error: " + e.getMessage());
            }
        }
    }

    @FXML
    private void buttonMetaDataNamesOfAllForeignKeys_OnClick(ActionEvent event) {
        try {

        List<String> tableNames = MetaDAO.getForeignKeysFromInformationSchema();

        metaNamesOfAllForeignKeys.clear();
        for (String tableName : tableNames) {
            metaNamesOfAllForeignKeys.appendText(tableName + "\n");
        }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                metaNamesOfAllForeignKeys.setText("No connection to the database, check the internet connection");
            } else {
                metaNamesOfAllForeignKeys.setText("Error: " + e.getMessage());
            }
        }
    }

    @FXML
    private void buttonMetaDataNamesOfColumnsInProduct_OnClick(ActionEvent event) {
        try {

        List<String> tableNames = MetaDAO.getColumnNamesForProduct();

        metaNamesOfAllColumnsInProduct.clear();
        for (String tableName : tableNames) {
            metaNamesOfAllColumnsInProduct.appendText(tableName + "\n");
        }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                metaNamesOfAllColumnsInProduct.setText("No connection to the database, check the internet connection");
            } else {
                metaNamesOfAllColumnsInProduct.setText("Error: " + e.getMessage());
            }
        }
    }

    @FXML
    private void buttonMetaDataHigestColumn_OnClick(ActionEvent event) {
        try {

        List<String> tableNames = MetaDAO.getColumnNamesForHighest();

        metaTextFieldHigestNumber.clear();
        for (String tableName : tableNames) {
            metaTextFieldHigestNumber.appendText(tableName + "\n");
        }
        } catch (SQLException e) {
            if (e.getErrorCode() == 0) {
                metaTextFieldHigestNumber.setText("No connection to the database, check the internet connection");
            } else {
                metaTextFieldHigestNumber.setText("Error: " + e.getMessage());
            }
        }
    }
}
