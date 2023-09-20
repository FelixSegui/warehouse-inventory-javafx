package se.lu.ics.data;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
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
    public static void updateSupplierListFromDB(){
        String query = "SELECT * FROM Supplier";
        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            supplierList.clear();
            while (resultSet.next()) {
                String supplierId = resultSet.getString("SupplierID");
                String supplierName = resultSet.getString("SupplierName");
                Supplier supplier = new Supplier(supplierId, supplierName);
                supplierList.add(supplier);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void createSupplier(Supplier supplier) throws SQLException {
        String sql = "INSERT INTO supplier (supplierId, supplierName) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, supplier.getSupplierId());
            statement.setString(2, supplier.getSupplierName());
            statement.executeUpdate();
        }
 

     }

 public static ObservableList<Supplier> getSupplierList() {
    return supplierList;
}

    }