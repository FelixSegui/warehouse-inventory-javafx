package se.lu.ics.models;

public class Warehouse {
    private String warehouseId;
    private String warehouseName;
    private int MaxCapacity;

    public Warehouse(String warehouseId, String warehouseName, int MaxCapacitty) {
        this.warehouseId = warehouseId;
        this.warehouseName = warehouseName;
        this.MaxCapacity = MaxCapacitty;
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
    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }
    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }
    public void setMaxCapacitty(int MaxCapacitty) {
        this.MaxCapacity = MaxCapacitty;
    }


}
