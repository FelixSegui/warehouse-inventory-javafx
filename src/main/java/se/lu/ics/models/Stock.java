package se.lu.ics.models;

public class Stock {

    private Product product;
    private Warehouse warehouse;
    private int stockLevel;

    public Stock(Product product, Warehouse warehouse, int stockLevel) {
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

    public void setStockLevel(int stockLevel){
        if (stockLevel < 0){
                throw new IllegalArgumentException("Stock can't be negative");
        }   else if (stockLevel > this.warehouse.getWarehouseMaxCapacity() - this.checkCapacity()){
                throw new IllegalArgumentException("Stock can't be higher than max capacity");
        }   else {
            this.stockLevel = stockLevel;
        }
    }
    private int checkCapacity(){
        int totalStock = 0;
        for (Stock stock : this.warehouse.getStocksList()){
            totalStock += stock.getStockLevel();
        } return totalStock;
        
    }

}
