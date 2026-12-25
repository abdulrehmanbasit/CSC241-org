import java.io.Serializable;
import java.util.ArrayList;
import java.io.*;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class InferenceApp extends Application{

	public ArrayList<InferenceTask> A1= new ArrayList<>();
	public void start(Stage stage){

	Label l1 = new Label("Task Id");
	
	TextField t1 = new TextField();
	
	Label l2 = new Label("Model name");
	
	TextField t2 = new TextField();
	
	Label l3 = new Label("Items");
	TextField t3 = new TextField();
	


	Label l4 = new Label("Task Type");

	ComboBox<String> C1  = new ComboBox<>();
	
	Label l5 = new Label("Workload Level");
	
	ComboBox<String> C2  = new ComboBox<>();

	Button b1 = new Button("Add Task");
	Button b2 = new Button("Open Queue->");

	


	GridPane G1 = new GridPane();

	G1.setHgap(20);
	G1.setVgap(20);
	
	G1.add(l1,0,0);
	G1.add(t1 , 0,1);

	G1.add(l2 , 1,0);
	G1.add(t2 ,1,1);

	G1.add(l3 , 2,0);
	G1.add(t3 , 2,1);

	G1.add(l4 , 0,3);
	G1.add(C1 ,0,4);
	
	G1.add(l5 ,1,3);
	G1.add(C2 ,1,4);

	G1.add(b1,0,5);
	G1.add(b2,1,5);

	//b1.setonAction(){e->
	//("Task Added");}
	//b2.setOnAction(){e->
	//(stage.setScene(s2));}
	


	Scene s1 = new Scene(G1,400,400);
		stage.setScene(s1);
		stage.setTitle("Register Inference Task");
		stage.show();



	}	

		
	public static void main(String [] args){
			launch(args);
		}



}