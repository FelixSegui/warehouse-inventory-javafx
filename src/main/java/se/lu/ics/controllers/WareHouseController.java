package se.lu.ics.controllers;

import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.cell.PropertyValueFactory;
import se.lu.ics.data.WarehouseDAO;
import se.lu.ics.models.Warehouse;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;


public class WareHouseController {

    @FXML
    private TableView<Warehouse> warehouseTable;
    
    @FXML
    private TableColumn<Warehouse, String> warehouseIdColumn;
    
    @FXML
    private TableColumn<Warehouse, String> warehouseNameColumn;
    
    @FXML
    private TableColumn<Warehouse, Integer> warehouseMaxCapacityColumn;
    
    // Andra FXML-referenser och instansvariabler
    
    private Warehouse warehouse; // Referens till aktuellt lager
    
    // Initieringsmetod som körs när vyn laddas
    @FXML
    private void initialize() {
        // Konfigurera tabellkolumnerna
        warehouseIdColumn.setCellValueFactory(new PropertyValueFactory<>("Warehouse Id"));
        warehouseNameColumn.setCellValueFactory(new PropertyValueFactory<>("Warehouse Name"));
        warehouseMaxCapacityColumn.setCellValueFactory(new PropertyValueFactory<>("Warehouse Max Capacity"));

        warehouseTable.setItems(WarehouseDAO.getWarehouseList());
        
        // Ladda och visa lagerdata
        loadWarehouseData();
    }
    
    // Ladda lagerdata från databasen och visa den i tabellen
    private void loadWarehouseData() {
    try {
        // Fetch warehouse data from the database using WarehouseDAO
        List<Warehouse> warehouseList = WarehouseDAO.getWarehouseList();
        
        // Clear any existing items in the TableView
        warehouseTable.getItems().clear();
        
        // Add the fetched data to the TableView
        warehouseTable.getItems().addAll(warehouseList);
    } catch (Exception e) {
        // Handle any exceptions that might occur during data loading
        e.printStackTrace();
        // You can also show an error message to the user if necessary.
    }
}

    
    // Hantera händelser (t.ex. knapptryckningar)
    @FXML
    private void buttonCreateWarehouse_OnClick() {
        String warehouseId = textFieldWarehouseId.getText();
        String warehouseName = textFieldWarehouseName.getText();
        int warehouseMaxCapacity = Integer.parseInt(textFieldWarehouseMaxCapacity.getText());
   
    WarehouseDAO.createWarehouse(warehouseId, warehouseName, warehouseMaxCapacity);


    
        // Kod för att lägga till produkt i lager
    }
    
    @FXML
    private void handleRemoveProductButton(ActionEvent event) {
        // Kod för att ta bort produkt från lager
    }
    
    // Andra händelsehanteringsmetoder
    
    // Övriga hjälpmetoder och logik
}


    

