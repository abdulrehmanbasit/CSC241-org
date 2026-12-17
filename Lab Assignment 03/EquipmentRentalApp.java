import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.Scene;


public class EquipmentRentalApp extends Application{
	
	@Override 
	public void start(Stage stage){
		
		GridPane G1 = new GridPane();
		
		Scene S1 = new Scene(G1, 400,400);
	
		Label label1 = new Label("Student Name:");
		G1.add(label1, 0,0);
		G1.setHgap(20);
		G1.setVgap(20);

		TextField T1 = new TextField();
		G1.add(T1, 1,0);
		
		Label label2 = new Label("Registration No:");
		G1.add(label2, 0,1);
		G1.setHgap(20);
		G1.setVgap(20);


		TextField T2 = new TextField();
		G1.add(T2, 1,1);

		Button B1 = new Button("Next");
		G1.add(B1 ,2,4);

		B1.setOnAction(e ->
		 {System.out.println("Button 1 Clicked");
		 });
		
		GridPane G2 = new GridPane();

		Scene S2 = new Scene(G2 , 800,400);

		Label label3= new Label("Equipment Name:");
		G2.add(label3 , 0,0);
		G2.setHgap(20);
		G2.setVgap(20);

		TextField T3 = new TextField();
		G2.add(T3 , 1,0);

		Label label4= new Label("Daily Rate (Rs.):");
		G2.add(label4 , 0,1);
		G2.setHgap(20);
		G2.setVgap(20);

		TextField T4 = new TextField();
		G2.add(T4 ,1,1);

		Label label5= new Label("Rental Days:");
		G2.add(label5 , 2,1);
		G2.setHgap(20);
		G2.setVgap(20);

		TextField T5 = new TextField();
		G2.add(T3 ,2,2);




		Button B2 = new Button("Calculate Rental");
		G2.add(B2 ,2,4);

		B2.setOnAction(e ->
		 {System.out.println("Button 2 Clicked");
		 });


		Button B3 = new Button("Back");
		G2.add(B3 ,3,4);

		B3.setOnAction(e ->
		 {System.out.println("Button 3 Clicked");
		 });



		Button B4 = new Button("Clear");
		G2.add(B4 ,4,4);

		B4.setOnAction(e ->
		 {System.out.println("Button 4 Clicked");
		 });


		Button B5 = new Button("Exit");
		G2.add(B5 ,5,4);

		B5.setOnAction(e ->
		 {System.out.println("Button 5 Clicked");
		 });
	
		
		stage.setScene(S1);
		stage.setTitle("Equipment Rental");
		stage.show();

		}



	public static void main(String args[]){
		launch(args);

	}




}