package se.lu.ics.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Warehouse {
    private String warehouseId;
    private String warehouseName;
    private int warehouseMaxCapacity;

    private ObservableList<Product> products = FXCollections.observableArrayList();;

    public Warehouse(String warehouseId, String warehouseName, int MaxCapacity) {
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.warehouseMaxCapacity = MaxCapacity;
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
    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }
    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }
    public void warehouseMaxCapacity(int warehouseMaxCapacity) {
        this.warehouseMaxCapacity = warehouseMaxCapacity;
    }

    public ObservableList<Product> getProducts() {
        return products;
    }

    public void setProducts(ObservableList<Product> products) {
        this.products = products;
    }

}
