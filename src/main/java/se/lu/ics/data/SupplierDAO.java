package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import se.lu.ics.models.Supplier;
import se.lu.ics.models.Warehouse;
import se.lu.ics.models.Product;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SupplierDAO {
    private Connection connection;

    public SupplierDAO(Connection connection) {
        this.connection = connection;
    }

    private static ObservableList<Supplier> supplierList = FXCollections.observableArrayList();

    static {
        updateSupplierListFromDB();
    }

    public static void updateSupplierListFromDB() {
        String query = "SELECT * FROM Supplier";
        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            supplierList.clear();
            while (resultSet.next()) {
                String supplierId = resultSet.getString("SupplierID");
                String supplierName = resultSet.getString("SupplierName");
                String supplierEmail = resultSet.getString("supplierEmail"); // Retrieve email with lowercase
                Supplier supplier = new Supplier(supplierId, supplierName, supplierEmail); // Pass email
                supplierList.add(supplier);


            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void createSupplier(String supplierId, String supplierName, String supplierEmail) {
        String query = "INSERT INTO Supplier (supplierId, supplierName, supplierEmail) VALUES (?, ?, ?)";
        try (Connection connection = ConnectionHandler.getConnection()) {

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, supplierId);
            statement.setString(2, supplierName);
            statement.setString(3, supplierEmail); // Set email parameter with lowercase
            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {

                Supplier supplier = new Supplier(supplierId, supplierName, supplierEmail); // Pass email
                supplierList.add(supplier); 
                
                supplier.getProducts().forEach(product -> {
                    product.setProductSupplier(supplier);
                });
                
            
            }
        } catch (SQLException e) {
            // Error handling
            e.printStackTrace();
        }
    }

    public static String generateSupplierId() {
     
        UUID uuid = UUID.randomUUID();
        String supplierId = "S" + uuid.toString().substring(0, 4); 

        return supplierId;
    }

    public static void updateSupplier(Supplier supplier, String newSupplierName, String newSupplierEmail) {
        String query = "UPDATE Supplier SET supplierName = ?, supplierEmail = ? WHERE supplierId = ?";

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, newSupplierName);
            statement.setString(2, newSupplierEmail); // Set email parameter with lowercase
            statement.setString(3, supplier.getSupplierId());

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                // Update the supplier object
                supplier.setSupplierName(newSupplierName);
                supplier.setSupplierEmail(newSupplierEmail); // Set email parameter with lowercase
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Handle database-related errors
        }
    }


    public static void deleteSupplier(String supplierId) {
        String query = "DELETE FROM Supplier WHERE supplierId = ?";

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, supplierId);

            int rowsDeleted = statement.executeUpdate();

            if (rowsDeleted > 0) {
                // If one or more rows were deleted, remove the product from the observable list
                supplierList.removeIf(supplier -> supplier.getSupplierId().equals(supplierId));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Handle database-related errors
        }
    }

    public static Supplier getSupplierById(String supplierId) throws SQLException {
        String sql = "SELECT * FROM Supplier WHERE supplierId = ?";

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, supplierId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String tempSupplierId = resultSet.getString("supplierId");  
                    String supplierName = resultSet.getString("supplierName");
                    String supplierEmail = resultSet.getString("supplierEmail");
                    
                    return new Supplier(tempSupplierId, supplierName, supplierEmail);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Supplier readSupplier(String supplierId){
        for (Supplier supplier : supplierList){
            if (supplier.getSupplierId().equals(supplierId)){
                return supplier;
            }
        } return null;
    }

    public static ObservableList<Supplier> getSupplierList() {
        return supplierList;
    }
}
