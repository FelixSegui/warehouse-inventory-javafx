package se.lu.ics;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load the FXML file
        Parent root = FXMLLoader.load(getClass().getResource("main-view.fxml"));

        Scene scene = new Scene(root);

        primaryStage.setScene(scene);

        primaryStage.show();

    }

    public static void main(String[] args) {

        Properties connectionProperties = new Properties();

        try {
            FileInputStream stream = new FileInputStream("src/main/resources/config.properties");
            connectionProperties.load(stream);


        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Could not load properties file");
            System.exit(1);

        }
        launch(args);
    }

}
