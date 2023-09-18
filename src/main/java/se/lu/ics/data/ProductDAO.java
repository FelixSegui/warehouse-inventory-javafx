package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import se.lu.ics.models.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProductDAO {

    private static ObservableList<Product> productList = FXCollections.observableArrayList();

    private Connection connection;



    public ProductDAO(Connection connection) {
        this.connection = connection;
    }

    // Create new product
public void createProduct(Product product) throws SQLException {
    String sql = "INSERT INTO products (productId, productName, productCategory, stock) VALUES (?, ?, ?, ?)";
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, product.getProductId());
        statement.setString(2, product.getProductName());
        statement.setString(3, product.getProductCategory());
        statement.setInt(4, product.getStock());
        statement.executeUpdate();
    }
}

// get product by ID
public Product getProductById(String productId) throws SQLException {
    String sql = "SELECT * FROM products WHERE productId = ?";
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, productId);
        try (ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return mapResultSetToProduct(resultSet);
            }
            return null; // Produkt hittades inte
        }
    }
}

// get low stock products 
public List<Product> getLowStockProducts(int threshold) throws SQLException {
    String sql = "SELECT * FROM products WHERE stock < ?";
    List<Product> lowStockProducts = new ArrayList<>();
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setInt(1, threshold);
        try (ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Product product = mapResultSetToProduct(resultSet);
                lowStockProducts.add(product);
            }
        }
    }
    return lowStockProducts;
}

// Update products
public void updateProduct(Product product) throws SQLException {
    String sql = "UPDATE products SET productName = ?, productCategory = ?, stock = ? WHERE productId = ?";
    
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, product.getProductName());
        statement.setString(2, product.getProductCategory());
        statement.setInt(3, product.getStock());
        statement.setString(4, product.getProductId());
        
        int rowsUpdated = statement.executeUpdate();
        
        if (rowsUpdated == 0) {
            throw new SQLException("Failed to update product. Product with ID not found.");
        }
    }
}

// delete product 
public void deleteProduct(String productId) throws SQLException {
    String sql = "DELETE FROM products WHERE productId = ?";
    
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, productId);
        
        int rowsDeleted = statement.executeUpdate();
        
        if (rowsDeleted == 0) {
            throw new SQLException("Failed to delete product. Product with ID not found.");
        }
    }
}


public List<Product> getProductsByCategory(String productCategory) throws SQLException {
    String sql = "SELECT * FROM products WHERE productCategory = ?";
    List<Product> productsByCategory = new ArrayList<>();
    
    try (PreparedStatement statement = connection.prepareStatement(sql)) {
        statement.setString(1, productCategory);
        
        try (ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Product product = mapResultSetToProduct(resultSet);
                productsByCategory.add(product);
            }
        }
    }
    
    return productsByCategory;
}



    public ObservableList<Product> getProductList() {
        return productList;
    }
}