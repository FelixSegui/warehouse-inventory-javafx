package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import se.lu.ics.models.Product;
import se.lu.ics.models.Supplier;
import se.lu.ics.models.Warehouse;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class WarehouseDAO {

    private Connection connection;

    public WarehouseDAO(Connection connection) {
        this.connection = connection;
    }

    private static ObservableList<Warehouse> warehouseList = FXCollections.observableArrayList();

    static {
        updateWarehouseListFromDB();
    }

    // update warehouseList from DB
    public static void updateWarehouseListFromDB() {
        String query = "SELECT * FROM Warehouse";
        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            warehouseList.clear();
            while (resultSet.next()) {
                String warehouseId = resultSet.getString("warehouseId");
                String warehouseName = resultSet.getString("warehouseName");
                int MaxCapacity = resultSet.getInt("warehouseMaxCapacity");
                String address = resultSet.getString("warehouseLocation"); // Updated to retrieve address
                Warehouse warehouse = new Warehouse(warehouseId, warehouseName, MaxCapacity, address);
                warehouseList.add(warehouse);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Create Warehouse
    public static void createWarehouse(String warehouseId, String warehouseName, int MaxCapacity, String address) {
        String query = "INSERT INTO Warehouse (warehouseId, warehouseName, warehouseMaxCapacity, warehouseLocation) VALUES (?, ?, ?, ?)";
        try (Connection connection = ConnectionHandler.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, warehouseId);
            statement.setString(2, warehouseName);
            statement.setInt(3, MaxCapacity);
            statement.setString(4, address); // Set the address parameter

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                Warehouse warehouse = new Warehouse(warehouseId, warehouseName, MaxCapacity, address);
                warehouseList.add(warehouse);
            }
        } catch (SQLException e) {
            // TODO: Error handling
            e.printStackTrace();
        }
    }

    // Fetch Warehouse by id ------Behövs ej, right??
    public static Warehouse getWarehouseById(String warehouseId) throws SQLException {
        String sql = "SELECT * FROM Warehouse WHERE warehouseId = ?";
        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, warehouseId);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    String warehouseName = resultSet.getString("warehouseName");
                    int MaxCapacity = resultSet.getInt("warehouseMaxCapacity");
                    String address = resultSet.getString("warehouseLocation"); // Updated to retrieve address
                    return new Warehouse(warehouseId, warehouseName, MaxCapacity, address);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

        }
        return null; // Warehouse hittades inte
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

    // Hjälpmetod för att mappa ResultSet till Warehouse-objekt
    private Warehouse mapResultSetToWarehouse(ResultSet resultSet) throws SQLException {
        String warehouseId = resultSet.getString("warehouseId");
        String warehouseName = resultSet.getString("warehouseName");
        int maxCapacity = resultSet.getInt("warehouseMaxCapacity");
        String address = resultSet.getString("warehouseLocation"); // Updated to retrieve address

        Warehouse warehouse = new Warehouse(warehouseId, warehouseName, maxCapacity, address);
        return warehouse;
    }

    public static String generateWarehouseId() {
        // You can use UUID.randomUUID() to generate a random UUID and then extract a
        // portion of it as the product ID.
        UUID uuid = UUID.randomUUID();
        String warehouseId = "Warehouse_" + uuid.toString().substring(0, 4); // Assuming you want an 8-character product
                                                                             // ID

        return warehouseId;
    }
//metadata ska flyttas till egen dao
    public static List<String> getTableNamesFromInformationSchema() {
        String sql = "SELECT table_name FROM information_schema.tables";
        List<String> tableNames = new ArrayList<>();

        try (Connection connection = ConnectionHandler.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String tableName = resultSet.getString("table_name");
                tableNames.add(tableName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tableNames;
    }

    public static ObservableList<Warehouse> getWarehouseList() {
        return warehouseList;
    }
}
