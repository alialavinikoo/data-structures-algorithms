import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.text.Text;

public class Main extends Application {

    private final HashProject hashProject = new HashProject();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Hash Table Manager");

        TextField keyField = new TextField();
        keyField.setPromptText("Enter Key");
        keyField.getStyleClass().add("input-field");

        TextField valueField = new TextField();
        valueField.setPromptText("Enter Value");
        valueField.getStyleClass().add("input-field");

        Button insertButton = new Button("Insert");
        insertButton.getStyleClass().add("button");

        Button searchButton = new Button("Search");
        searchButton.getStyleClass().add("button");

        Button deleteButton = new Button("Delete");
        deleteButton.getStyleClass().add("button");

        Button displayButton = new Button("Display");
        displayButton.getStyleClass().add("button");

        Button deleteMainButton = new Button("Delete from Main");
        deleteMainButton.getStyleClass().add("button");

        Button deleteSecondaryButton = new Button("Delete from Secondary");
        deleteSecondaryButton.getStyleClass().add("button");

        Button exitButton = new Button("Exit");
        exitButton.getStyleClass().add("exit-button");

        ScrollPane tableScrollPane = new ScrollPane();
        GridPane tableGrid = new GridPane();
        tableGrid.setPadding(new Insets(10));
        tableGrid.setVgap(10);
        tableGrid.setHgap(10);
        tableScrollPane.setContent(tableGrid);

        VBox inputBox = new VBox(10, keyField, valueField, insertButton, searchButton, deleteButton,
                displayButton, deleteMainButton, deleteSecondaryButton, exitButton);
        inputBox.setPadding(new Insets(10));
        inputBox.setPrefWidth(250);
        inputBox.setStyle("-fx-background-color: #F0F0F0; -fx-border-radius: 10px; -fx-background-radius: 10px;");

        BorderPane root = new BorderPane();
        root.setLeft(inputBox);
        root.setCenter(tableScrollPane);

        insertButton.setOnAction(e -> {
            String key = keyField.getText();
            String value = valueField.getText();
            if (!key.isEmpty() && !value.isEmpty()) {
                hashProject.insert(key, value);
                tableGrid.getChildren().clear();
            } else {
                displayMessage("Key and Value cannot be empty.");
            }
        });

        searchButton.setOnAction(e -> {
            String key = keyField.getText();
            if (!key.isEmpty()) {
                String result = hashProject.search(key);
                displayMessage("Search result for key " + key + ": " + result);
            } else {
                displayMessage("Key cannot be empty.");
            }
        });

        deleteButton.setOnAction(e -> {
            String key = keyField.getText();
            if (!key.isEmpty()) {
                boolean deleted = hashProject.delete(key);
                displayMessage(deleted ? "Deleted key: " + key : "Key not found: " + key);
            } else {
                displayMessage("Key cannot be empty.");
            }
        });

        displayButton.setOnAction(e -> {
            displayHashTable(tableGrid);
        });

        deleteMainButton.setOnAction(e -> {
            String key = keyField.getText();
            if (!key.isEmpty()) {
                boolean deleted = hashProject.firstLeveDelete(key);
                displayMessage(deleted ? "Deleted key from Main: " + key : "Key not found in Main: " + key);
            } else {
                displayMessage("Key cannot be empty.");
            }
        });

        deleteSecondaryButton.setOnAction(e -> {
            String key = keyField.getText();
            if (!key.isEmpty()) {
                boolean deleted = hashProject.secondLevelDelete(key);
                displayMessage(deleted ? "Deleted key from Secondary: " + key : "Key not found in Secondary: " + key);
            } else {
                displayMessage("Key cannot be empty.");
            }
        });

        exitButton.setOnAction(e -> primaryStage.close());

        Scene scene = new Scene(root, 1000, 600);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm()); // Adding the stylesheet
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void displayMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void displayHashTable(GridPane tableGrid) {
        int primarySize = 23;
        tableGrid.getChildren().clear();

        for (int i = 0; i < primarySize; i++) {
            Text indexLabel = new Text("Index " + i);
            tableGrid.add(indexLabel, 0, i);

            if (hashProject.primaryTable[i] != null) {
                Text mainKeyValue = new Text("Key: " + hashProject.primaryTable[i].getKey() + " Value: " + hashProject.primaryTable[i].getValue());
                tableGrid.add(mainKeyValue, 1, i);

                Text secondaryText = new Text("Secondary Table: " + hashProject.primaryTable[i].displaySecondLevel());
                tableGrid.add(secondaryText, 2, i);
            } else {
                Text emptyText = new Text("Empty");
                tableGrid.add(emptyText, 1, i);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
