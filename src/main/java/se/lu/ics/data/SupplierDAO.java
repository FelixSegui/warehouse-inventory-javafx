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

 public ObservableList<Supplier> getSupplierList() {
    return supplierList;
}


    public void createSupplier(Supplier supplier) throws SQLException {
        String sql = "INSERT INTO products (productId, productName, productCategory, stock) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, supplier.getSupplierId());
            statement.setString(2, supplier.getSupplierName());
            statement.executeUpdate();
        }
 

     }
}