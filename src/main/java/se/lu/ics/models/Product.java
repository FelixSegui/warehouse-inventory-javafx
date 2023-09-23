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

    private ObservableList<Stock> stocksList = FXCollections.observableArrayList();

    private ObservableList<Warehouse> warehousesList = FXCollections.observableArrayList();

    public Product(String productId, String productName, String productCategory, Supplier productSupplier) {
        this.productId = productId;
        this.productName = productName;
        this.productCategory = productCategory;
        this.productSupplier = productSupplier;
    }

    public void addWarehouseStock(Stock warehouseStock) {
        stocksList.add(warehouseStock);
    }

    public void removeWarehouseStock(Stock warehouseStock) {
        stocksList.remove(warehouseStock);
    }

    public void addWarehouse(Warehouse warehouse) {
        warehousesList.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse) {
        warehousesList.remove(warehouse);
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

    public ObservableList<Stock> getWarehouseStocks() {
        return stocksList;
    }

    public void setStocksList(ObservableList<Stock> stocksList) {
        this.stocksList = stocksList;

    }

    public String getSupplierId() {
        return productSupplier.getSupplierId();

    }

    public ObservableList<Warehouse> getWarehousesList() {
        return warehousesList;
    }

    public void setWarehousesList(ObservableList<Warehouse> warehousesList) {
        this.warehousesList = warehousesList;
    }

}
