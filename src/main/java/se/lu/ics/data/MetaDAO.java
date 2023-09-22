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

    private ObservableList<String> metaList = FXCollections.observableArrayList(); 
    private ObservableList<String> metaList2 = FXCollections.observableArrayList(); 
    private ObservableList<String> metaList3 = FXCollections.observableArrayList(); 
    private ObservableList<String> metaList4 = FXCollections.observableArrayList();


    // Metadata from database (table names)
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

    public ObservableList<String> getMetaList() {
        return metaList;
    }

 //Names of all primary keys in our database
 public static List<String> getPrimaryKeysFromInformationSchema() { 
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

    public ObservableList<String> getMetaList2() {
        return metaList2;
    }





//Names of all foreign keys in our database
 public static List<String> getForeignKeysFromInformationSchema() { 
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

    public ObservableList<String> getMetaList3() {
        return metaList2;
    }

//Names of all columns in the Product table of your database
public static List<String> getColumnNamesForProduct() { 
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

    public ObservableList<String> getMetaList4() {
        return metaList2;
    }








}
