package se.lu.ics.models;

public class WarehouseStock {

    private Product product;
    private Warehouse warehouse;
    private int stockLevel;

    public WarehouseStock(Product product, Warehouse warehouse, int stockLevel) {
        this.product = product;
        this.warehouse = warehouse;
        this.stockLevel = stockLevel;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel;
    }

}
