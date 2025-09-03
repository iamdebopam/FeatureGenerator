package Gui;

import Generator.PomGenerator;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class MainApp extends Application {

    private final List<Dependency> dependencies = new ArrayList<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Gui.Dependency Selector");

        // Browse Button
        Button browseButton = new Button("Browse Excel");
        Label fileLabel = new Label("No file selected");
        browseButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files", "*.xlsx"));
            File file = fileChooser.showOpenDialog(primaryStage);
            if (file != null) {
                fileLabel.setText(file.getAbsolutePath());
                loadDependencies(); // Simulate loading dependencies
            }
        });

        // TableView for Dependencies
        TableView<Dependency> tableView = new TableView<>();
        TableColumn<Dependency, Boolean> selectColumn = new TableColumn<>("Select");
        selectColumn.setCellValueFactory(param -> param.getValue().selectedProperty());
        selectColumn.setCellFactory(CheckBoxTableCell.forTableColumn(selectColumn));

        TableColumn<Dependency, String> nameColumn = new TableColumn<>("Gui.Dependency");
        nameColumn.setCellValueFactory(param -> param.getValue().nameProperty());

        tableView.getColumns().addAll(selectColumn, nameColumn);
        tableView.setItems(javafx.collections.FXCollections.observableArrayList(dependencies));

        // Generate Button
        Button generateButton = new Button("Generate POM");
        generateButton.setOnAction(e -> {
            List<Dependency> selectedDependencies = new ArrayList<>();
            for (Dependency dependency : dependencies) {
                if (dependency.isSelected()) {
                    selectedDependencies.add(dependency);
                }
            }
            try {
                PomGenerator.generatePomFile("generated-framework");
                //Generator.PomGenerator.generatePomFile("generated-framework", selectedDependencies);
                showAlert("Success", "POM file generated successfully!");
            } catch (Exception ex) {
                showAlert("Error", "Failed to generate POM file: " + ex.getMessage());
            }
        });

        // Layout
        VBox layout = new VBox(10, browseButton, fileLabel, tableView, generateButton);
        layout.setStyle("-fx-padding: 10;");
        primaryStage.setScene(new Scene(layout, 600, 400));
        primaryStage.show();
    }

    private void loadDependencies() {
        // Simulate loading dependencies (replace with actual Excel reading logic)
        dependencies.clear();
        dependencies.add(new Dependency("org.seleniumhq.selenium:selenium-java:4.12.0"));
        dependencies.add(new Dependency("io.cucumber:cucumber-java:7.14.0"));
        dependencies.add(new Dependency("io.cucumber:cucumber-testng:7.14.0"));
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}