package se.lu.ics.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MetaDAO {

    private Connection connection; // Remove static

    public MetaDAO(Connection connection) {
        this.connection = connection;
    }

    // Metadata from database (table names)
    public static List<String> getTableNamesFromInformationSchema() throws SQLException {
        {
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
    }

    // Names of all primary keys in our database
    public static List<String> getPrimaryKeysFromInformationSchema()  throws SQLException{
        String sql = "SELECT constraint_name, table_name, column_name FROM information_schema.key_column_usage WHERE constraint_name IN (  SELECT constraint_name FROM information_schema.table_constraints WHERE constraint_type = 'PRIMARY KEY')";
        List<String> tableNames = new ArrayList<>();

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String tableName = resultSet.getString("column_name");
                tableNames.add(tableName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tableNames;
    }

    // Names of all foreign keys in our database
    public static List<String> getForeignKeysFromInformationSchema() throws SQLException {
        String sql = "SELECT constraint_name, table_name, column_name FROM information_schema.key_column_usage WHERE constraint_name IN ( SELECT constraint_name FROM information_schema.table_constraints WHERE constraint_type = 'Foreign KEY')";
        List<String> tableNames = new ArrayList<>();

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String tableName = resultSet.getString("column_name");
                tableNames.add(tableName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tableNames;
    }

    // Names of all columns in the Product table of your database
    public static List<String> getColumnNamesForProduct() throws SQLException{
        String sql = "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = 'Product'";
        List<String> tableNames = new ArrayList<>();

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String tableName = resultSet.getString("column_name");
                tableNames.add(tableName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tableNames;
    }

    // Name of table with highes number of rows
    public static List<String> getColumnNamesForHighest() throws SQLException {
        String sql = "SELECT TOP 1 t.NAME AS TABLE_NAME, SUM(p.rows) AS NumberOfRows FROM sys.tables t JOIN sys.partitions p ON t.object_id = p.object_id WHERE p.index_id IN(0, 1) GROUP BY t.NAME ORDER BY NumberOfRows DESC";
        List<String> tableNames = new ArrayList<>();

        try (Connection connection = ConnectionHandler.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String tableName = resultSet.getString("TABLE_NAME");
                String numberOfRows = resultSet.getString("NUmberOfRows");
                tableNames.add(tableName);
                tableNames.add(numberOfRows);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tableNames;
    }

}
