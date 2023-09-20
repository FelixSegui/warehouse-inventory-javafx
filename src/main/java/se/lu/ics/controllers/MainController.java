package se.lu.ics.controllers;

import se.lu.ics.data.ConnectionHandler;
import se.lu.ics.data.ProductDAO;
import se.lu.ics.data.WarehouseDAO;
import se.lu.ics.models.Product;
import se.lu.ics.models.Warehouse;
import se.lu.ics.models.Supplier;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Button;

import java.sql.Connection;
import java.sql.SQLException;

import javafx.collections.ObservableList;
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
    private TextField warehouseTextFieldName;

    @FXML
    private ComboBox<String> warehouseComboBoxProductName;

    @FXML
    private ComboBox<String> warehouseComboBoxWarehouse;

    // Product

    @FXML
    private TableView<Product> productTableView;

    @FXML
    private TextField productTextFieldName;

    @FXML
    private ComboBox<String> productComboBoxCategory;

    @FXML
    private ComboBox<String> productComboBoxSupplier;

    @FXML
    private Button productButtonCreate;

    @FXML
    private TableColumn<Product, String> productTableColumnId;

    @FXML
    private TableColumn<Product, String> productTableColumnName;

    @FXML
    private TableColumn<Product, String> productTableColumnCategory;

    // Supplier

    @FXML
    private TableView<Supplier> supplierTableView;

    @FXML
    private Button supplierButtonCreate;

    @FXML
    private TextField supplierTextFieldName;

    public void initialize() {

            try {
        productTableColumnId.setCellValueFactory(new PropertyValueFactory<>("productId"));
        productTableColumnName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        productTableColumnCategory.setCellValueFactory(new PropertyValueFactory<>("productCategory"));

        ObservableList<Product> productList = ProductDAO.getProductList();
        if (productList != null) {
            productTableView.setItems(productList);
        } else {

            System.out.println("Product list is null!");
        }
    } catch (NullPointerException e) {
        System.out.println("A NullPointerException occurred in the initialize method!");
        e.printStackTrace();
    }
}
}



    


