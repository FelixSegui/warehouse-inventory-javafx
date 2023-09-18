package se.lu.ics.data;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import se.lu.ics.models.Product;
import se.lu.ics.models.Warehouse;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class SupplierDAO {
    public void createSupplier(Supplier supplier) throws SQLException {
        String sql = "INSERT INTO products (productId, productName, productCategory, stock) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getProductId());
            statement.setString(2, product.getProductName());
            statement.setString(3, product.getProductCategory());
            statement.setInt(4, product.getStock());
            statement.executeUpdate();
        }
  
    
    

}
