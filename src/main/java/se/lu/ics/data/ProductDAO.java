package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import se.lu.ics.models.Product;
import se.lu.ics.models.Supplier;
import se.lu.ics.models.Warehouse;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProductDAO {
    private static Connection connection;

    public ProductDAO(Connection connection) {
        this.connection = connection;
    }

    private static ObservableList<Product> productList = FXCollections.observableArrayList();

    // Populate the list from the database
    static {
        updateProductListFromDB();
    }

    public static void updateProductListFromDB() {
        String query = "SELECT * FROM Product";
        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            productList.clear();
            while (resultSet.next()) {
                String productId = resultSet.getString("productId");
                String productName = resultSet.getString("productName");
                String productCategory = resultSet.getString("productCategory");

                Supplier productSupplier = SupplierDAO.getSupplierById(resultSet.getString("supplierID"));

                Product product = new Product(productId, productName, productCategory, productSupplier);
                productList.add(product);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Load products from database
    public void loadProductsFromDatabase() throws SQLException {
        String sql = "SELECT * FROM Product"; // Modify the query to match your database schema
        productList.clear(); // Clear existing data (optional)

        try (Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Product product = mapResultSetToProduct(resultSet);
                productList.add(product);
            }
        }
    }

    // Create new product
    public static void createProduct(String productId, String productName, String productCategory,
            Supplier productSupplier) {
        String query = "INSERT INTO Product (productId, productName, productCategory, supplierID) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionHandler.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, productId);
            statement.setString(2, productName);
            statement.setString(3, productCategory);
            statement.setString(4, productSupplier.getSupplierId());
            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                Product product = new Product(productId, productName, productCategory, productSupplier);
                productList.add(product);

                productSupplier.getProducts().add(product);

            }
        } catch (SQLException e) {
            // Handle the exception (log or throw)
            e.printStackTrace();
        }
    }

    // Find product by productId
    public static Product getProductNameById(String productId) throws SQLException {
        String sql = "SELECT * FROM Product WHERE productId = ?";

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, productId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String productName = resultSet.getString("productName");
                    String productCategory = resultSet.getString("productCategory");
                    Supplier productSupplier = SupplierDAO.getSupplierById(resultSet.getString("supplierID"));
                    return new Product(productId, productName, productCategory, productSupplier);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }



    // get low stock products
    public List<Product> getLowStockProducts(int threshold) throws SQLException {
        String sql = "SELECT * FROM Product WHERE stock < ?";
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
    public static void updateProduct(Product product, String newProductName, String newProductCategory,
            Supplier newProductSupplier) throws SQLException {
        String updateQuery = "UPDATE Product SET productName = ?, productCategory = ?, supplierId = ? WHERE productId = ?";

        try (Connection connection = ConnectionHandler.getConnection()) {
            PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
            updateStatement.setString(1, newProductName);
            updateStatement.setString(2, newProductCategory);
            updateStatement.setString(3, newProductSupplier.getSupplierId());
            updateStatement.setString(4, product.getProductId());

            int rowsUpdated = updateStatement.executeUpdate();

            if (rowsUpdated > 0) {
                // Update was successful, update the in-memory product's data
                product.setProductName(newProductName);
                product.setProductCategory(newProductCategory);
                product.setProductSupplier(newProductSupplier);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteProduct(String productId) {
        String query = "DELETE FROM Product WHERE productId = ?";

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, productId);

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                // If one or more rows were deleted, remove the product from the observable list
                productList.removeIf(product -> product.getProductId().equals(productId));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Handle database-related errors
        }
    }

    // list for products by a certain category
    public static ObservableList<Product> getProductsByCategory(String productCategory) throws SQLException {
        ObservableList<Product> products = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Product WHERE productCategory = ?";
        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, productCategory);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Product product = ProductDAO.getProductNameById(resultSet.getString("productId"));

                    products.add(product);
                }
            }

        }
        return products;

    }

        //Find all products with a certain supplierId
    public static ObservableList<Product> getProductsBySupplierId(String supplierId) throws SQLException{
        String sql = "SELECT * FROM Product WHERE supplierID = ?";
        ObservableList<Product> products = FXCollections.observableArrayList();
        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, supplierId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Product product = mapResultSetToProduct(resultSet);
                    products.add(product);
                
            }
        } 
        }

        return products;
    }

    // calcualate total products
    public int getTotalProductCount() throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM Product";
        try (Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)) {
            if (resultSet.next()) {
                return resultSet.getInt("total");
            }
            return 0;
        }
    }


    // list of all products in a certain warehouse
    public List<Product> getProductsByWarehouse(String warehouseId) throws SQLException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT p.* FROM Product p JOIN warehouses_products wp ON p.productId = wp.productId WHERE wp.warehouseId = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, warehouseId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Product product = mapResultSetToProduct(resultSet);
                    products.add(product);
                }
            }
        }
        return products;
    }

    // Hjälpmetod för att mappa ResultSet till Product-objekt
    private static Product mapResultSetToProduct(ResultSet resultSet) throws SQLException {
        String productId = resultSet.getString("productId");
        String productName = resultSet.getString("productName");
        String productCategory = resultSet.getString("productCategory");

        String supplierId = resultSet.getString("supplierId");
        String supplierName = resultSet.getString("supplierName");
        String supplierEmail = resultSet.getString("supplierEmail");

        Supplier productSupplier = new Supplier(supplierId, supplierName, supplierEmail);
        return new Product(productId, productName, productCategory, productSupplier);
    }

    public static String generateProductId() {

        UUID uuid = UUID.randomUUID();
        String productId = "P" + uuid.toString().substring(0, 4); // Assuming you want an 8-character product ID

        return productId;
    }

    public static ObservableList<Product> getProductList() {
        return productList;
    }

    // Amount of products within the system
    public static String getAmountOfProducts() {
        String sql = "SELECT COUNT(*) AS total_count FROM Product";
        String totalCount = "0"; // Default value in case of an error

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                totalCount = resultSet.getString("total_count");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return totalCount;
    }

    // Amount of products with stock below 50
    public static List<String> getProductsBelow50() {
        String sql = "SELECT p.productId, p.productName, s.stock, s.warehouseId FROM Product p JOIN Stock s ON p.productId = s.productId WHERE s.stock < 50";
        List<String> productsList = new ArrayList<>();

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String productId = resultSet.getString("productId");
                String productName = resultSet.getString("productName");
                String stock = resultSet.getString("stock");
                String warehouseId = resultSet.getString("warehouseId");

                String productInfo = productId + ", " + productName + ", " + stock + ", " + warehouseId;
                productsList.add(productInfo);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return productsList;
    }

}