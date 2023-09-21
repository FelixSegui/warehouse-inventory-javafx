package se.lu.ics.models;

public class Warehouse {
    private String warehouseId;
    private String warehouseName;
    private int warehouseMaxCapacity;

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

}
