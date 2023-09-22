package se.lu.ics.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Warehouse {
    private String warehouseId;
    private String warehouseName;
    private int warehouseMaxCapacity;
    private String warehouseAddress;

    private ObservableList<Product> products = FXCollections.observableArrayList();

    private ObservableList<Stock> stocksList = FXCollections.observableArrayList();

    public Warehouse(String warehouseId, String warehouseName, int warehouseMaxCapacity, String warehouseAddress) {
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.warehouseMaxCapacity = warehouseMaxCapacity;
        this.warehouseAddress = warehouseAddress;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public void addWarehouseStock(Stock warehouseStock) {
        stocksList.add(warehouseStock);
    }

    public void removeWarehouseStock(Stock warehouseStock) {
        stocksList.remove(warehouseStock);
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public int getWarehouseMaxCapacity() {
        return warehouseMaxCapacity;
    }
    public String getWarehouseAddress(){
        return warehouseAddress;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public void setWarehouseMaxCapacity(int warehouseMaxCapacity) {
        this.warehouseMaxCapacity = warehouseMaxCapacity;
    }
    public void setWarehouseAddress(String warehouseAddress) {
        this.warehouseAddress = warehouseAddress;

    }

    public ObservableList<Product> getProducts() {
        return products;
    }

    public void setProducts(ObservableList<Product> products) {
        this.products = products;
    }

    public ObservableList<Stock> getStocksList() {
        return stocksList;
    }

    public void setStocksList(ObservableList<Stock> stocksList) {
        this.stocksList = stocksList;
    }

}
