import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.TextField;



public class GUI2 extends Application {

    @Override
    public void start(Stage stage) {

        Label label = new Label("Welcome Abdul Rehman");

        HBox layout = new HBox();
        layout.getChildren().add(label);

        Scene scene = new Scene(layout, 400, 300);

        stage.setTitle("GUI2");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
