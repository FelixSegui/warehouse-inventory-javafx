package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import se.lu.ics.models.Product;
import se.lu.ics.models.Stock;
import se.lu.ics.models.Supplier;
import se.lu.ics.models.Warehouse;

public class StockDAO {

    private static ObservableList<Stock> stocksList = FXCollections.observableArrayList();

    static {
        updateProductAndWarehouseListsFromDB();
    }

    public static void updateProductAndWarehouseListsFromDB() {
        String query = "SELECT * FROM Stock";

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery()) {
            stocksList.clear();

            while (resultSet.next()) {
                Product product = ProductDAO.getProductNameById(resultSet.getString("productId"));
                Warehouse warehouse = WarehouseDAO.getWarehouseById(resultSet.getString("warehouseId"));
                int stockLevel = resultSet.getInt("stock");

                Stock stock = new Stock(product, warehouse, stockLevel);
                stocksList.add(stock);
                product.addStock(stock);
                warehouse.addStock(stock);
            }

    
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void createStock(Product product, Warehouse warhouse, int stockLevel) throws SQLException {

        String query = "INSERT INTO Stock (productId, warehouseId, stock) VALUES (?, ?, ?)";
        try (Connection connection = ConnectionHandler.getConnection()) {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, product.getProductId());
            statement.setString(2, warhouse.getWarehouseId());
            statement.setInt(3, stockLevel);

            int rowsInserted = statement.executeUpdate();

            if (rowsInserted > 0) {
                Stock stock = new Stock(product, warhouse, stockLevel);
                stocksList.add(stock);

                warhouse.addStock(stock);
                product.addStock(stock);

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static void updateStock(Product product, Warehouse warehouse, int newStockLevel) throws SQLException {
        String updateQuery = "UPDATE Stock SET stock = ? WHERE productId = ? AND warehouseId = ?";
        
        try (Connection connection = ConnectionHandler.getConnection()) {
            PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
            updateStatement.setInt(1, newStockLevel);
            updateStatement.setString(2, product.getProductId());
            updateStatement.setString(3, warehouse.getWarehouseId());
            
            int rowsUpdated = updateStatement.executeUpdate();
            
            if (rowsUpdated > 0) {
                // Update was successful, update the in-memory stocksList
                Stock existingStock = findStock(product, warehouse);
                if (existingStock != null) {
                    existingStock.setStockLevel(newStockLevel);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteStock(Product product, Warehouse warehouse) throws SQLException {
        String deleteQuery = "DELETE FROM Stock WHERE productId = ? AND warehouseId = ?";
        
        try (Connection connection = ConnectionHandler.getConnection()) {
            PreparedStatement deleteStatement = connection.prepareStatement(deleteQuery);
            deleteStatement.setString(1, product.getProductId());
            deleteStatement.setString(2, warehouse.getWarehouseId());
            
            int rowsDeleted = deleteStatement.executeUpdate();
            
            if (rowsDeleted > 0) {
                // Delete was successful, update the in-memory stocksList
                Stock existingStock = findStock(product, warehouse);
                if (existingStock != null) {
                    stocksList.remove(existingStock);

                    warehouse.removeStock(existingStock);
                    product.removeStock(existingStock);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Helper method to find a stock in the in-memory list
    private static Stock findStock(Product product, Warehouse warehouse) {
        for (Stock stock : stocksList) {
            if (stock.getProduct().equals(product) && stock.getWarehouse().equals(warehouse)) {
                return stock;
            }
        }
        return null;
    }


        // Method to control combined stock level based on warehouse capacity
        public static void controlStockLevel(Warehouse warehouse) {
            int maxCapacity = warehouse.getWarehouseMaxCapacity(); // Assuming you have a getMaxCapacity method in Warehouse class
            int totalStock = 0;
    
            // Calculate the total stock level for all products in the warehouse
            for (Stock stock : stocksList) {
                if (stock.getWarehouse().equals(warehouse)) {
                    totalStock += stock.getStockLevel();
                }
            }
    
            if (totalStock > maxCapacity) {
          
    
                throw new IllegalArgumentException("Total stock exceeds warehouse capacity");
            }
        }
    
    
    


    // Other methods...

    public static ObservableList<Stock> getStockList() {
        return stocksList;
    }

}
