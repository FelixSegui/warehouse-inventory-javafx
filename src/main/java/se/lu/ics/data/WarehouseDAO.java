package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import se.lu.ics.models.Warehouse;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class WarehouseDAO {

    private static ObservableList<Warehouse> warehouseList = FXCollections.observableArrayList();


    
    private Connection connection;

    public WarehouseDAO(Connection connection) {
        this.connection = connection;
    }

    // Create Warehouse
    public void createWarehouse(Warehouse warehouse) throws SQLException {
        String sql = "INSERT INTO warehouses (warehouseId, warehouseName, maxCapacity) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, warehouse.getWarehouseId());
            statement.setString(2, warehouse.getWarehouseName());
            statement.setInt(3, warehouse.getMaxCapacity());
            statement.executeUpdate();
        }
    }
  
    // Fetch Warehouse by id ------Behövs ej, right??
    public Warehouse getWarehouseById(String warehouseId) throws SQLException {
        String sql = "SELECT * FROM warehouses WHERE warehouseId = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, warehouseId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToWarehouse(resultSet);
                }
                return null; // Warehouse hittades inte
            }
        }
    }

    // Fetch information on all Warehouses
    public List<Warehouse> getAllWarehouses() throws SQLException {
        String sql = "SELECT * FROM warehouses";
        List<Warehouse> warehouses = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                warehouses.add(mapResultSetToWarehouse(resultSet));
            }
        }
        return warehouses;
    }

    // Retrieve information on warehouses that store every type of product. 
    public List<Warehouse> getWarehousesStoringEveryProduct() throws SQLException {
    String sql = "SELECT w.* FROM warehouses w JOIN products p " +
                 "LEFT JOIN warehouse_products wp ON p.productId = wp.productId AND w.warehouseId = wp.warehouseId " +
                 "GROUP BY w.warehouseId " +
                 "HAVING COUNT(DISTINCT p.productId) = (SELECT COUNT(*) FROM products)";
    
    List<Warehouse> warehouses = new ArrayList<>();
    
    try (PreparedStatement statement = connection.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {
        while (resultSet.next()) {
            warehouses.add(mapResultSetToWarehouse(resultSet));
        }
    }
    
    return warehouses;
}






    // Övriga metoder för att uppdatera eller radera Warehouses kan läggas till här

    // Hjälpmetod för att mappa ResultSet till Warehouse-objekt ----------vet ej om denna kommer behövas.
    private Warehouse mapResultSetToWarehouse(ResultSet resultSet) throws SQLException {
        Warehouse warehouse = new Warehouse(
            resultSet.getString("warehouseId"),
            resultSet.getString("warehouseName")
        );
        warehouse.setMaxCapacity(resultSet.getInt("maxCapacity"));
        return warehouse;
    }

    public static ObservableList<Warehouse> getWarehouseList() {
        return warehouseList;
    }
    //om vi inte ska ha denna som static måste vi skapa en instans av WarehouseDAO i WareHouseController
    //och sedan skriva WarehouseDAO.getWarehouseList() i warehouseTable.setItems(WarehouseDAO.getWarehouseList());
}
