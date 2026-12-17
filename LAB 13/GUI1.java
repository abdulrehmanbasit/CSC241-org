import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.Scene;


public class GUI1 extends Application{
	
	@Override 
	public void start(Stage stage){
		
		GridPane G1 = new GridPane();
		
		Scene S1 = new Scene(G1, 400,400);
	
		Label label1 = new Label("Name:");
		G1.add(label1, 0,0);
		G1.setHgap(10);
		G1.setVgap(10);
		TextField T1 = new TextField();
		G1.add(T1, 1,0);
		
		Label label2 = new Label("Reg. No:");
		G1.add(label2, 0,1);
		G1.setHgap(10);
		G1.setVgap(10);


		TextField T2 = new TextField();
		G1.add(T2, 1,1);
	
		Label label3 = new Label("Marks:");
		G1.add(label3, 0,2);
		G1.setHgap(10);
		G1.setVgap(10);

		TextField T3 = new TextField();
		G1.add(T3, 1,2);


		Button B1 = new Button ("Display");
		G1.add(B1 ,2,4);


		B1.setOnAction(e-> {
  		String name = T1.getText();
            	String regNo = T2.getText();
            	String marks= T3.getText();	

			System.out.println("Student Registered Successfully! " +
                        name + " - " + regNo + " - " + marks);
		});



		Button B2 = new Button ("Exit");
		G1.add(B2 ,3,4);


		B2.setOnAction(e-> {
			stage.close();
		});
		
		stage.setScene(S1);
		stage.setTitle("GUI 1");
		stage.show();

		}



	public static void main(String args[]){
		launch(args);

	}




}