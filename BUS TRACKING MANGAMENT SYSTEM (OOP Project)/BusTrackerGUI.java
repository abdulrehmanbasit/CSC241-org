import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

/**
 * BusTrackerGUI is the JavaFX frontend.
 * Form 1: Input Form   Form 2: Output Form   Form 3: Error popup
 * It only talks to BusManager (never to the file directly).
 */
public class BusTrackerGUI extends Application {

    private BusManager manager = new BusManager();

    private Stage primaryStage;
    private Scene inputScene;
    private Scene outputScene;

    // Input form controls
    private TextField regField;
    private TextField nameField;
    private TextField phoneField;
    private TextField routeField;
    private TextField locationField;
    private ComboBox<String> statusBox;
    private Label messageLabel;

    // Output form control
    private TableView<Bus> table;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("Bus Tracker Management System");

        inputScene = createInputScene();
        outputScene = createOutputScene();

        // Load saved records; if this fails, show the Error Form
        try {
            manager.loadFromFile();
        } catch (BusException e) {
            showError(e.getMessage());
        }

        primaryStage.setScene(inputScene);
        primaryStage.show();
    }

    // =====================================================
    // FORM 1: INPUT FORM
    // =====================================================
    private Scene createInputScene() {
        Label title = new Label("Add New Bus");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        regField = new TextField();
        regField.setPromptText("e.g. ABC-123");
        nameField = new TextField();
        phoneField = new TextField();
        phoneField.setPromptText("11 digits, e.g. 03001234567");
        routeField = new TextField();
        routeField.setPromptText("e.g. Lahore-Islamabad");
        locationField = new TextField();

        statusBox = new ComboBox<String>();
        statusBox.getItems().addAll("On Time", "Delayed", "Arrived");
        statusBox.setValue("On Time");

        // Labels and fields arranged in a grid
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Bus Registration Number:"), 0, 0);
        grid.add(regField, 1, 0);
        grid.add(new Label("Driver Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Driver Phone Number:"), 0, 2);
        grid.add(phoneField, 1, 2);
        grid.add(new Label("Route:"), 0, 3);
        grid.add(routeField, 1, 3);
        grid.add(new Label("Current Location:"), 0, 4);
        grid.add(locationField, 1, 4);
        grid.add(new Label("Bus Status:"), 0, 5);
        grid.add(statusBox, 1, 5);

        Button addButton = new Button("Add Bus");
        Button viewButton = new Button("View Records");
        Button clearButton = new Button("Clear Fields");

        // Each button runs one method when clicked
        addButton.setOnAction(e -> handleAddBus());
        viewButton.setOnAction(e -> showOutputForm());
        clearButton.setOnAction(e -> clearFields());

        HBox buttons = new HBox(10, addButton, viewButton, clearButton);

        messageLabel = new Label("");
        messageLabel.setTextFill(Color.GREEN);

        VBox root = new VBox(15, title, grid, buttons, messageLabel);
        root.setPadding(new Insets(20));

        return new Scene(root, 450, 400);
    }

    private void handleAddBus() {
        try {
            manager.addBus(regField.getText(), nameField.getText(),
                           phoneField.getText(), routeField.getText(),
                           locationField.getText(), statusBox.getValue());
            clearFields();
            messageLabel.setText("Bus added and saved successfully.");
        } catch (BusException e) {
            messageLabel.setText("");
            showError(e.getMessage());
        }
    }

    private void clearFields() {
        regField.clear();
        nameField.clear();
        phoneField.clear();
        routeField.clear();
        locationField.clear();
        statusBox.setValue("On Time");
        messageLabel.setText("");
    }

    // =====================================================
    // FORM 2: OUTPUT FORM
    // =====================================================
    private Scene createOutputScene() {
        Label title = new Label("Registered Buses");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        table = new TableView<Bus>();

        // Each column takes a Bus and returns the text to display
        TableColumn<Bus, String> numberCol = new TableColumn<Bus, String>("Bus Number");
        numberCol.setCellValueFactory(
            data -> new SimpleStringProperty(data.getValue().getRegNumber()));

        TableColumn<Bus, String> driverCol = new TableColumn<Bus, String>("Driver Name");
        driverCol.setCellValueFactory(
            data -> new SimpleStringProperty(data.getValue().getDriver().getName()));

        TableColumn<Bus, String> routeCol = new TableColumn<Bus, String>("Route");
        routeCol.setCellValueFactory(
            data -> new SimpleStringProperty(data.getValue().getRoute()));

        TableColumn<Bus, String> locationCol = new TableColumn<Bus, String>("Current Location");
        locationCol.setCellValueFactory(
            data -> new SimpleStringProperty(data.getValue().getLocation()));

        TableColumn<Bus, String> statusCol = new TableColumn<Bus, String>("Bus Status");
        statusCol.setCellValueFactory(
            data -> new SimpleStringProperty(data.getValue().getStatus()));

        numberCol.setPrefWidth(100);
        driverCol.setPrefWidth(130);
        routeCol.setPrefWidth(150);
        locationCol.setPrefWidth(130);
        statusCol.setPrefWidth(90);

        table.getColumns().add(numberCol);
        table.getColumns().add(driverCol);
        table.getColumns().add(routeCol);
        table.getColumns().add(locationCol);
        table.getColumns().add(statusCol);

        Button searchButton = new Button("Search Bus");
        Button locationButton = new Button("Update Location");
        Button statusButton = new Button("Update Status");
        Button backButton = new Button("Back to Input Form");

        searchButton.setOnAction(e -> handleSearch());
        locationButton.setOnAction(e -> handleUpdateLocation());
        statusButton.setOnAction(e -> handleUpdateStatus());
        backButton.setOnAction(e -> primaryStage.setScene(inputScene));

        HBox buttons = new HBox(10, searchButton, locationButton, statusButton, backButton);

        VBox root = new VBox(15, title, table, buttons);
        root.setPadding(new Insets(20));

        return new Scene(root, 700, 450);
    }

    // Reload the table from the manager's ArrayList, then switch scenes
    private void showOutputForm() {
        refreshTable();
        primaryStage.setScene(outputScene);
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(manager.getAllBuses()));
    }

    // Ask for a registration number, then highlight that bus in the table
    private void handleSearch() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Search Bus");
        dialog.setHeaderText("Search by registration number");
        dialog.setContentText("Registration number:");

        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            try {
                Bus found = manager.searchBus(result.get());
                table.getSelectionModel().select(found);
                table.scrollTo(found);
            } catch (BusException e) {
                showError(e.getMessage());
            }
        }
    }

    // Update the location of the bus selected in the table
    private void handleUpdateLocation() {
        Bus selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a bus from the table first.");
            return;
        }

        TextInputDialog dialog = new TextInputDialog(selected.getLocation());
        dialog.setTitle("Update Location");
        dialog.setHeaderText("Bus " + selected.getRegNumber());
        dialog.setContentText("New location:");

        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            try {
                manager.updateBus(selected.getRegNumber(), result.get());
                table.refresh();
            } catch (BusException e) {
                showError(e.getMessage());
            }
        }
    }

    // Update the status of the bus selected in the table
    private void handleUpdateStatus() {
        Bus selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a bus from the table first.");
            return;
        }

        ChoiceDialog<String> dialog =
            new ChoiceDialog<String>(selected.getStatus(), "On Time", "Delayed", "Arrived");
        dialog.setTitle("Update Status");
        dialog.setHeaderText("Bus " + selected.getRegNumber());
        dialog.setContentText("New status:");

        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            try {
                manager.updateStatus(selected.getRegNumber(), result.get());
                table.refresh();
            } catch (BusException e) {
                showError(e.getMessage());
            }
        }
    }

    // =====================================================
    // FORM 3: ERROR FORM (small popup window with its own scene)
    // =====================================================
    private void showError(String message) {
        Stage errorStage = new Stage();
        errorStage.setTitle("Error");
        errorStage.initModality(Modality.APPLICATION_MODAL);  // blocks main window

        Label heading = new Label("Error");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        heading.setTextFill(Color.RED);

        Label messageText = new Label(message);
        messageText.setWrapText(true);
        messageText.setMaxWidth(300);

        Button okButton = new Button("OK");
        okButton.setOnAction(e -> errorStage.close());

        VBox root = new VBox(15, heading, messageText, okButton);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        errorStage.setScene(new Scene(root, 350, 170));
        errorStage.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}