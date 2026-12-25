import java.util.ArrayList;
import java.io.*;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class InferenceApp2 extends Application{
	public void start(Stage stage){
	Label l6 = new Label("Budget(credits)");
	
	TextField t4 = new TextField();
	

	
	Label l7 = new Label("Queue/Batch Plan");
	TextArea T1 = new TextArea("Wait| T102| vision|Image|12|2|106 \nReady| T102| vision|Image|12|2|25 \nReady| T103| vision|Image|12|2|45 \nReady| T102| vision|Image|12|2|30 \n");

	Button b3 = new Button("Build Plan");
	Button b4 = new Button("Show All");
	Button b5 = new Button("<-Back");
	Button b6 = new Button("Save Queue");
	Button b7 = new Button("Load Queue");
	GridPane G2 = new GridPane();

	G2.setHgap(20);
	G2.setVgap(20);
	
	G2.add(l6,0,0);
	G2.add(t4 , 0,1);
	
	G2.add(l7,1,0);
	G2.add(T1 ,1,1);

	G2.add(b3, 0,2);
	G2.add(b4 ,0,3);

	G2.add(b5 , 0,6);
	G2.add(b6 , 1,6);
	G2.add(b7 , 2,6);

	//b3.setonAction(){e->
	//("b3.setScene(s1)");}
	//b3.setOnAction(){e->
	//(stage.setScene(s2));}

	Scene s2 = new Scene(G2,800,800);
		stage.setScene(s2);
		stage.setTitle("Inference Queue and Batch Queue");
		stage.show();
	}
		public static void main(String [] args){
			launch(args);
		}



}