package se.lu.ics.models;

import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Supplier {
    private String supplierId;
    private String supplierName;
    private String email;
  

    private ObservableList<Product> products = FXCollections.observableArrayList();;

    public Supplier(String supplierId, String supplierName, String email) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.email = email;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public ObservableList<Product> getProducts() {
        return products;
    }

    public void setProducts(ObservableList<Product> products) {
        this.products = products;
    }
    public String getEmail() {
        return email
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
