package se.lu.ics.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Warehouse {
    private String warehouseId;
    private String warehouseName;
    private int MaxCapacity;
    private String address;

    private ObservableList<Product> products = FXCollections.observableArrayList();

    private ObservableList<WarehouseStock> warehouseStocks = FXCollections.observableArrayList();

    public Warehouse(String warehouseId, String warehouseName, int MaxCapacity, String address) {
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.MaxCapacity = MaxCapacity;
        this.address = address;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public int getMaxCapacity() {
        return MaxCapacity;
    }
    public String getAddress(){
        return address;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public void setMaxCapacity(int MaxCapacity) {
        this.MaxCapacity = MaxCapacity;
    }
    public void setAddress(String address) {
        this.address = address;

    }

    public ObservableList<Product> getProducts() {
        return products;
    }

    public void setProducts(ObservableList<Product> products) {
        this.products = products;
    }

    public ObservableList<WarehouseStock> getWarehouseStocks() {
        return warehouseStocks;
    }

    public void setWarehouseStocks(ObservableList<WarehouseStock> warehouseStocks) {
        this.warehouseStocks = warehouseStocks;
    }

}
