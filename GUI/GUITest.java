import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import javafx.scene.layout.GridPane;
import javafx.scene.Scene;

public class GUITest extends Application{

	@Override
	public void start(Stage stage){

		GridPane layout=new GridPane();
		Scene scene=new Scene(layout, 800,400);

		Label nameLabel=new Label("Name");
		layout.add(nameLabel,0,0);
		layout.setHgap(20);

		TextField name=new TextField();
		layout.add(name,1,0);


		Label emailLabel=new Label("Email");
		layout.add(emailLabel,0,1);
		layout.setHgap(20);

		TextField email=new TextField();
		layout.add(email,1,1);
	
		Label regnoLabel=new Label("Reg.NO");
		layout.add(regnoLabel,0,2);
		layout.setHgap(20);

		TextField regno=new TextField();
		layout.add(regno,1,2);

		stage.setScene(scene);
		stage.setTitle("GUI Test");
		stage.show();
		


	}

	public static void main(String args[]){
		launch(args);

	}

}