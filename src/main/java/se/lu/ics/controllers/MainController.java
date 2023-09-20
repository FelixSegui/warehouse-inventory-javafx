package se.lu.ics.controllers;

import se.lu.ics.models.Product;
import se.lu.ics.models.Warehouse;
import se.lu.ics.models.Supplier;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;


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

    // Supplier

    @FXML
    private TableView<Supplier> supplierTableView;

    @FXML
    private Button supplierButtonCreate;

    @FXML
    private TextField supplierTextFieldName;
}
