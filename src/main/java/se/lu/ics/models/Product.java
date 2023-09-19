package se.lu.ics.models;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Product {

    private String productId;
    private String productName;
    private String productCategory;


    public Product(String productId, String productName, String productCategory) {
        this.productId = productId;
        this.productName = productName;
        this.productCategory = productCategory;
    }
     // Metod för att mappa ResultSet till Product-objekt
    public static Product mapResultSetToProduct(ResultSet resultSet) throws SQLException {
        String productId = resultSet.getString("productId");
        String productName = resultSet.getString("productName");
        String productCategory = resultSet.getString("productCategory");


        // Skapa ett nytt Product-objekt med hämtad information
        Product product = new Product(productId, productName, productCategory);

        return product;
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


}
 
