
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.Scene;

public class EquipmentRentalApp extends Application {

    @Override
    public void start(Stage stage) {

        // FIRST FORM
        GridPane G1 = new GridPane();

        Scene S1 = new Scene(G1, 400, 400);

        G1.setHgap(20);
        G1.setVgap(20);

        Label label1 = new Label("Student Name:");
        G1.add(label1, 0, 0);

        TextField T1 = new TextField();
        G1.add(T1, 1, 0);

        Label label2 = new Label("Registration No:");
        G1.add(label2, 0, 1);

        TextField T2 = new TextField();
        G1.add(T2, 1, 1);

        Button B1 = new Button("Next");
        G1.add(B1, 1, 3);


        // SECOND FORM
        GridPane G2 = new GridPane();

        Scene S2 = new Scene(G2, 800, 400);

        G2.setHgap(20);
        G2.setVgap(20);

        Label label3 = new Label("Equipment Name:");
        G2.add(label3, 0, 0);

        TextField T3 = new TextField();
        G2.add(T3, 1, 0);

        Label label4 = new Label("Daily Rate (Rs.):");
        G2.add(label4, 0, 1);

        TextField T4 = new TextField();
        G2.add(T4, 1, 1);

        Label label5 = new Label("Rental Days:");
        G2.add(label5, 0, 2);

        TextField T5 = new TextField();
        G2.add(T5, 1, 2);


        // BUTTONS

        Button B2 = new Button("Calculate Rental");
        G2.add(B2, 1, 4);

        Button B3 = new Button("Back");
        G2.add(B3, 2, 4);

        Button B4 = new Button("Clear");
        G2.add(B4, 3, 4);

        Button B5 = new Button("Exit");
        G2.add(B5, 4, 4);


        // NEXT BUTTON
        B1.setOnAction(e -> {
            stage.setScene(S2);
        });

        // BACK BUTTON
        B3.setOnAction(e -> {
            stage.setScene(S1);
        });

        // CLEAR BUTTON
        B4.setOnAction(e -> {
            T3.clear();
            T4.clear();
            T5.clear();
        });

        // EXIT BUTTON
        B5.setOnAction(e -> {
            stage.close();
        });

        // CALCULATE BUTTON
        B2.setOnAction(e -> {

            try {
                double rate = Double.parseDouble(T4.getText());
                int days = Integer.parseInt(T5.getText());

                double total = rate * days;

                Alert alert = new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Rental Details");
                alert.setHeaderText("Rental Calculation");

                alert.setContentText(
                    "Equipment: " + T3.getText() +
                    "\nDaily Rate: Rs. " + rate +
                    "\nRental Days: " + days +
                    "\nTotal Amount: Rs. " + total
                );

                alert.showAndWait();

            } catch (NumberFormatException ex) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Please enter valid rate and rental days.");
                alert.showAndWait();
            }
        });


        stage.setScene(S1);
        stage.setTitle("Equipment Rental");
        stage.show();
    }


    public static void main(String args[]) {
        launch(args);
    }
}
