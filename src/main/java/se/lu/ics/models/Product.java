package se.lu.ics.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Product {

    private String productId;
    private String productName;
    private String productCategory;
    private Supplier productSupplier;


    private ObservableList<WarehouseStock> warehouseStocks = FXCollections.observableArrayList();

    ObservableList<String> categoriesList = FXCollections.observableArrayList();

    public Product(String productId, String productName, String productCategory, Supplier productSupplier) {
        this.productId = productId;
        this.productName = productName;
        this.productCategory = productCategory;
        this.productSupplier = productSupplier;
    }

    public Product(String productId, String productName) {
        this.productId = productId;
        this.productName = productName;
    }
    

    public void addWarehouseStock(WarehouseStock warehouseStock) {
        warehouseStocks.add(warehouseStock);
    }

    public void removeWarehouseStock(WarehouseStock warehouseStock) {
        warehouseStocks.remove(warehouseStock);
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String name) {
        this.productName = name;
    }

    public Supplier getProductSupplier() {
        return productSupplier;
    }

    public void setProductSupplier(Supplier productSupplier) {
        this.productSupplier = productSupplier;
    }

    public ObservableList<WarehouseStock> getWarehouseStocks() {
        return warehouseStocks;
    }

    public void setWarehouseStocks(ObservableList<WarehouseStock> warehouseStocks) {
        this.warehouseStocks = warehouseStocks;


    }

    public ObservableList<String> getCategoriesList() {
        return categoriesList;
    }

    public void setCategoriesList(ObservableList<String> categoriesList) {
        this.categoriesList = categoriesList;
    }

}
