package se.lu.ics.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Warehouse {
    private String warehouseId;
    private String warehouseName;
    private int warehouseMaxCapacity;
    private String warehouseAddress;

    private ObservableList<Stock> stocksList = FXCollections.observableArrayList();

    public Warehouse(String warehouseId, String warehouseName, int warehouseMaxCapacity, String warehouseAddress) {
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.warehouseMaxCapacity = warehouseMaxCapacity;
        this.warehouseAddress = warehouseAddress;
    }

    public void addStock(Stock stock) {
        stocksList.add(stock);
    }

    public void removeStock(Stock stock) {
        stocksList.remove(stock);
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

    public String getWarehouseAddress() {
        return warehouseAddress;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public void setWarehouseMaxCapacity(int warehouseMaxCapacity) {
        if (warehouseMaxCapacity < 0) {
            throw new IllegalArgumentException("Maximum capacity can't be negative");
        }
        
        int currentStockLevel = 0;
        for (Stock stock : stocksList) {
            currentStockLevel += stock.getStockLevel();
        }
    
        if (warehouseMaxCapacity < currentStockLevel) {
            throw new IllegalArgumentException("Maximum capacity cannot be set lower than the current stock level");
        }
    
        this.warehouseMaxCapacity = warehouseMaxCapacity;
    }
    

    public void setWarehouseAddress(String warehouseAddress) {
        this.warehouseAddress = warehouseAddress;

    }

    public ObservableList<Stock> getStocksList() {
        return stocksList;
    }

    public void setStocksList(ObservableList<Stock> stocksList) {
        this.stocksList = stocksList;
    }

}
