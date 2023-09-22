package se.lu.ics.controllers;

import se.lu.ics.data.ConnectionHandler;
import se.lu.ics.data.ProductDAO;
import se.lu.ics.data.SupplierDAO;
import se.lu.ics.data.WarehouseDAO;
import se.lu.ics.models.Product;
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

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

public class MainController {

    // Warehouse
    @FXML
    private TableView<Warehouse> warehouseTableView;

    @FXML
    private Button warehouseButtonCreate;

    @FXML
    private TextField warehouseTextfieldName;

    @FXML
    private TextField warehouseTextfieldMaxStock;

    @FXML
    private TextField addressTextField;

    @FXML
    private ComboBox<String> warehouseComboBoxProductId;

    @FXML
    private ComboBox<String> warehouseComboBoxWarehouseId;

    @FXML
    private TableColumn<Warehouse, String> columnWarehouseId;

    @FXML
    private TableColumn<Warehouse, String> columnWarehouseName;

    @FXML
    private TableColumn<Warehouse, Integer> columnWarehouseMaxCapacity;

    @FXML
    private TableColumn<Warehouse, String> columnWarehouseAddress;

    // Product

    @FXML
    private TableView<Product> productTableView;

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
    private TableColumn<Product, String> columnProductId;

    @FXML
    private TableColumn<Product, String> columnProductName;

    @FXML
    private TableColumn<Product, String> columnCategory;

    @FXML
    private TableColumn<Product, Supplier> columnproductSupplier;

    @FXML
    private ComboBox<String> productComboBoxProductId;

    @FXML
    private ComboBox<String> productComboBoxCategoryShowProduct;

    @FXML
    private Button productButtonShowId;

    @FXML
    private TableView<Product> tableviewProductId;

    @FXML
    private TableColumn<Product, String> columnProductSearchIdName;

    @FXML
    private Label productLabel;

    // Supplier

    @FXML
    private TableView<Supplier> supplierTableView;

    @FXML
    private Button supplierButtonCreate;

    @FXML
    private Button supplierButtonDelete;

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
    private Label supplierMessageLabel;

    public ObservableList<String> categoriesList = FXCollections.observableArrayList(
            "Electronics",
            "Groceries",
            "Fashion");

    public void initialize() {

        // Product
        columnProductId.setCellValueFactory(new PropertyValueFactory<>("productId"));
        columnProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        columnCategory.setCellValueFactory(new PropertyValueFactory<>("productCategory"));
        columnproductSupplier.setCellValueFactory(new PropertyValueFactory<>("productSupplier"));
        productTableView.setItems(ProductDAO.getProductList());

        System.out.println(ProductDAO.getProductList());

        productComboBoxSupplier.setItems(SupplierDAO.getSupplierList());


        // populate comboboxes in Product tab
        ObservableList<String> categories = FXCollections.observableArrayList(
                "Electronics",
                "Fashion",
                "Groceries");

        productComboBoxCategory.setItems(categories);

        productComboBoxCategoryShowProduct.setItems(categories);

        productComboBoxProductId.setItems(ProductDAO.getProductList().stream().map(Product::getProductId)
                .collect(Collectors.toCollection(FXCollections::observableArrayList)));

        // Supplier!

        columnSupplierId.setCellValueFactory(new PropertyValueFactory<>("supplierId"));
        columnSupplierName.setCellValueFactory(new PropertyValueFactory<>("supplierName"));
        columnSupplierEmail.setCellValueFactory(new PropertyValueFactory<>("supplierEmail"));
        supplierTableView.setItems(SupplierDAO.getSupplierList());

        System.out.println(SupplierDAO.getSupplierList());

        // Warehouse
        columnWarehouseId.setCellValueFactory(new PropertyValueFactory<>("warehouseId"));
        columnWarehouseName.setCellValueFactory(new PropertyValueFactory<>("warehouseName"));
        columnWarehouseMaxCapacity.setCellValueFactory(new PropertyValueFactory<>("warehouseMaxCapacity"));
        columnWarehouseAddress.setCellValueFactory(new PropertyValueFactory<>("warehouseAddress"));
        warehouseTableView.setItems(WarehouseDAO.getWarehouseList());

        System.out.println(WarehouseDAO.getWarehouseList());

        // populate comboboxes in warehouse tab
        warehouseComboBoxProductId.setItems(ProductDAO.getProductList().stream().map(Product::getProductId)
                .collect(Collectors.toCollection(FXCollections::observableArrayList)));

        warehouseComboBoxWarehouseId.setItems(WarehouseDAO.getWarehouseList().stream().map(Warehouse::getWarehouseId)
                .collect(Collectors.toCollection(FXCollections::observableArrayList)));


            


    }


    //Buttons in product tab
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
        if (selectedProduct != null)
            ;

        String productId = selectedProduct.getProductId();
        ProductDAO.deleteProduct(productId); // Call the deleteProduct method in ProductDAO
        ProductDAO.updateProductListFromDB();
        productTableView.setItems(ProductDAO.getProductList());
    }



    //Buttons in warehouse tab

    @FXML
    private void supplierButtonDelete_OnClick() {

        Supplier selectedSupplier = supplierTableView.getSelectionModel().getSelectedItem();

        // Check if a product is selected
        if (selectedSupplier != null)
            ;

        String supplierId = selectedSupplier.getSupplierId();
        SupplierDAO.deleteSupplier(supplierId); // Call the deleteProduct method in ProductDAO
        SupplierDAO.updateSupplierListFromDB();
        supplierTableView.setItems(SupplierDAO.getSupplierList());
    }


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
        } else {
            try {
                // Generate a UUID-based product ID
                String warehouseId = WarehouseDAO.generateWarehouseId();
                int warehouseMaxCapacity = Integer.parseInt(warehouseMaxCapacityStr);
                // Call the createWarehouse method with the address parameter
                WarehouseDAO.createWarehouse(warehouseId, warehouseName, warehouseMaxCapacity, address);
            } catch (Exception e) {
                // Handle other exceptions that may occur
                e.printStackTrace(); // You can replace this with proper error handling.
            }
            warehouseTableView.refresh();
            WarehouseDAO.updateWarehouseListFromDB();
        }
    }

/* 

    @FXML
    public void buttonAddProductToWarehouse_OnClick() {
        String productId = warehouseComboBoxProductId.getSelectionModel().getSelectedItem();
        String warehouseId = warehouseComboBoxWarehouseId.getSelectionModel().getSelectedItem();

        if (productId.isEmpty() || warehouseId.isEmpty()) {
            // Display an error message or take appropriate action to inform the user.
            // For example, showing a dialog or setting an error label.
            System.out.println("Please fill in all fields.");
        } else {
            try {
                // Call the addProductToWarehouse method with the product ID and warehouse ID
                WarehouseDAO.addProductToWarehouse(productId, warehouseId);
            } catch (Exception e) {
                // Handle other exceptions that may occur
                e.printStackTrace(); // You can replace this with proper error handling.
            }
            warehouseTableView.refresh();
            WarehouseDAO.updateWarehouseListFromDB();
        }
    }

    */
    //Buttons in supplier tab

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

    // find product from a certain productId
    @FXML
    public void buttonProductId_OnClick() {
        String productId = productComboBoxProductId.getSelectionModel().getSelectedItem();
    
        if (productId == null || productId.isEmpty()) {
            // Display an error message in the label or somewhere else
            productLabel.setText("Please select a product ID.");
        } else {
            try {
                // Call a method to retrieve the product name based on the selected product ID
                String productName = ProductDAO.getProductNameById(productId);
                
                if (productName != null) {
                    // Clear the error message if a product is found
                    productLabel.setText("");
                    
                    // Clear any previous items in the TableView
                    tableviewProductId.getItems().clear();
                    
                    // Create a new Product object with the retrieved name
                    Product product = new Product(productId, productName);
                    
                    // Add the product to the TableView
                    tableviewProductId.getItems().add(product);
                } else {
                    // Handle the case where the product is not found
                    productLabel.setText("Product not found.");
                }
            } catch (Exception e) {
                // Handle other exceptions that may occur
                e.printStackTrace();
                
                // Display an error message in the label or somewhere else
                productLabel.setText("An error occurred.");
            }
        }
    }
    
    
    

}
