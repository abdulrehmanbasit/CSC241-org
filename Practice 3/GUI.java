import java.util.ArrayList;
import java.io.*;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.Comparator;



public  class GUI extends Application{

	public ArrayList<Student> A1 = new ArrayList<>();
	public void start(Stage stage){

	

	Label l1 = new Label("Student Name");
	
	TextField T1 = new TextField();
	
	Label l2 = new Label("Reg no");
	
	TextField T2 = new TextField();
	
	Label l3 = new Label("Subject");
	
	ComboBox<String> C1 = new ComboBox<>();

	Label l4 = new Label("Obtained Marks");

	TextField T3 = new TextField();
	
	Label l5 = new Label("Total Marks");
	
	TextField T4 = new TextField();

	Button b1 = new Button("Calculate Result");
	Button b2 = new Button("Add Record");

	Label l6 = new Label("Status");


	GridPane G1 = new GridPane();

	G1.setHgap(20);
	G1.setVgap(20);
	
	G1.add(l1,0,0);
	G1.add(T1 , 1,0);

	G1.add(l2 , 0,1);
	G1.add(T2 ,1,1);

	G1.add(l3 , 0,2);
	G1.add(C1 , 1,2);

	G1.add(l4 , 0,3);
	G1.add(T3 ,1,3);
	
	G1.add(l5 ,0,4);
	G1.add(T4 ,1,4);

	G1.add(b1,0,5);
	G1.add(b2,1,5);

	G1.add(l6, 0,6);
	
	
	b1.setOnAction(e ->{
	double obtained = Double.parseDouble(T3.getText());
    	double total = Double.parseDouble(T4.getText());
	Student s1 = new Student(
	T1.getText(),
	T2.getText(),
	C1.getValue(),
	obtained, 
	total);
	
	double percentage = s1.calculatePercentage();
	
	String grade = s1.getGrade();
	
 	l6.setText("Percentage: " + percentage +
               "% | Grade: " + grade);
	});

	Scene s1 = new Scene(G1, 800,800);

	stage.setScene(s1);
	stage.setTitle("GUI");
	stage.show();
	
	}
public static void main(String []args){
	launch(args);



}







}