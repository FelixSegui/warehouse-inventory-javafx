package se.lu.ics.models;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Product {

    private String productId;
    private String productName;
    private String productCategory;
    private Supplier productSupplier;
    private int productStock;

    public Product(String productId, String productName, String productCategory, Supplier productSupplier) {
        this.productId = productId;
        this.productName = productName;
        this.productCategory = productCategory;
        this.productSupplier = productSupplier;
        // Initialize productStock to a default value, e.g., 0
        this.productStock = productStock;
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

    public int getProductStock() {
        return productStock;
    }

    public void setProductStock(int stock) {
        this.productStock = stock;
    }

    public Supplier getProductSupplier() {
        return productSupplier;
    }

    public void setProductSupplier(Supplier productSupplier) {
        this.productSupplier = productSupplier;
    }



}
