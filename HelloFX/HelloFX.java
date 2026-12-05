import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
public class HelloFX extends Application {
@Override
public void start(Stage stage) {
Label label = new Label("Welcome to JavaFX!");
StackPane root = new StackPane(label);
Scene scene = new Scene(root, 400, 200);
stage.setTitle("Hello JavaFX");
stage.setScene(scene);
stage.show();
}
public static void main(String[] args) {
launch(args);
}
}