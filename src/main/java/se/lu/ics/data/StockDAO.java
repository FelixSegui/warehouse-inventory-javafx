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

            ProductDAO.getProductList().clear();
            WarehouseDAO.getWarehouseList().clear();

            while (resultSet.next()) {
                Product product = ProductDAO.getProductNameById(resultSet.getString("productId"));
                Warehouse warehouse = WarehouseDAO.getWarehouseById(resultSet.getString("warehouseId"));
                int stockLevel = resultSet.getInt("stock");

                if (product == null || warehouse == null) {
                    // Handle the case where either the product or warehouse is not found
                    // You can log an error, skip this record, or take other appropriate action
                    continue;
                }

                Stock stock = new Stock(product, warehouse, stockLevel);

                // Add the product to the warehouse if needed
                warehouse.addProduct(product);
                product.addWarehouse(warehouse);

                // Add the stock to the warehouse and product
                warehouse.addWarehouseStock(stock);
                product.addWarehouseStock(stock);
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

                warhouse.addWarehouseStock(stock);
                product.addWarehouseStock(stock);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }



    }


    

    // Other methods...

    public static ObservableList<Stock> getStockList() {
        return stocksList;
    }

}
