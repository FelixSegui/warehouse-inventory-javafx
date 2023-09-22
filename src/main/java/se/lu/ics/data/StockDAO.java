package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import se.lu.ics.models.Product;
import se.lu.ics.models.Stock;
import se.lu.ics.models.Supplier;
import se.lu.ics.models.Warehouse;

public class StockDAO {

    /*

        static {
        updateProductAndWarehouseListsFromDB();
    }

    public static void updateProductAndWarehouseListsFromDB() {
    String query = "SELECT * FROM Stock";

    try (Connection connection = ConnectionHandler.getConnection();
         PreparedStatement statement = connection.prepareStatement(query);
         ResultSet resultSet = statement.executeQuery()) {

            ProductDAO.getProductList().clear();
            WarehouseDAO.getWarehouseList().clear();

        while (resultSet.next()) {

            Product product = resultSet.getString("productId");

            Warehouse warehouse = resultSet.getString("warehouseId");

            int stockLevel = resultSet.getInt("stockLevel");

            Stock stock = new Stock(product, warehouse, stockLevel);
            
            ProductDAO.getProductList().add(product);

            String warehouseId = resultSet.getString("warehouseId");
            String warehouseName = resultSet.getString("warehouseName");
            int warehouseMaxCapacity = resultSet.getInt("warehouseMaxCapacity");
            String warehouseAddress = resultSet.getString("warehouseAddress");

            Warehouse warehouse = new Warehouse(warehouseId, warehouseName, warehouseMaxCapacity, warehouseAddress);
            WarehouseDAO.getWarehouseList().add(warehouse);

            // You can also add the product to the warehouse if needed
            warehouse.addProduct(product);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 */




   



    
}
