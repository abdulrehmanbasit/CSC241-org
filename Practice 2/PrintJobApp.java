import java.util.Comparator;

import java.util.ArrayList;
import java.io.*;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PrintJobApp extends Application {



    private ArrayList<PrintJob> jobs =
            new ArrayList<>();

    private final String FILE_NAME = "jobs.dat";

    private Stage window;



    private TextField jobId;
    private TextField documentName;
    private TextField pages;

    private ComboBox<String> printType;

    private Label status1;

    private TextField minimumCharge;
    private TextArea records;

    private Label displayedJobs;
    private Label totalCharge;
    private Label status2;

    private Scene scene1;
    private Scene scene2;




    @Override
    public void start(Stage stage) {

        window = stage;

        createForm1();
        createForm2();

        window.setTitle("Campus Print Job Register");

        window.setScene(scene1);

        window.show();
    }



    private void createForm1() {

        Label title = new Label(
                "Form 1: Register Print Job");

        Label l1 = new Label("Job ID");
        Label l2 = new Label("Document name");
        Label l3 = new Label("Pages");
        Label l4 = new Label("Print type");

        jobId = new TextField();
        jobId.setPromptText("Enter Job ID");

        documentName = new TextField();
        documentName.setPromptText("Enter document name");

        pages = new TextField();
        pages.setPromptText("Enter pages");

        printType = new ComboBox<>();

        printType.getItems().addAll(
                "B&W", "Colour");

        printType.setValue("B&W");

        Label connection =
                new Label("Connection: B&W / Colour");

        Button addJob = new Button("Add Job");

        Button viewJobs = new Button("View Jobs →");

        status1 = new Label(
                "Status: Ready to add a job.");

        
        GridPane grid = new GridPane();

        grid.setHgap(15);
        grid.setVgap(15);

        grid.add(l1, 0, 0);
        grid.add(jobId, 1, 0);

        grid.add(l2, 0, 1);
        grid.add(documentName, 1, 1);

        grid.add(l3, 0, 2);
        grid.add(pages, 1, 2);

        grid.add(l4, 0, 3);
        grid.add(printType, 1, 3);

        HBox buttons = new HBox(15,
                addJob, viewJobs);

        VBox root = new VBox(20,
                title,
                grid,
                connection,
                buttons,
                status1);

        root.setStyle("-fx-padding: 25;");

      
        addJob.setOnAction(e -> addJob());

        
        viewJobs.setOnAction(e -> openForm2());

        scene1 = new Scene(root, 550, 450);
    }


 

    private void addJob() {

        try {

            // Get input and trim spaces
            String id = jobId.getText().trim();

            String name = documentName.getText().trim();

            String pageText = pages.getText().trim();

            String type = printType.getValue();

         
            if (id.isEmpty() ||
                name.isEmpty() ||
                pageText.isEmpty() ||
                type == null) {

                status1.setText(
                        "Status: All fields are required.");

                return;
            }

          
            for (PrintJob j : jobs) {

                if (j.getJobId().equals(id)) {

                    status1.setText(
                            "Status: Job ID already exists.");

                    return;
                }
            }

            
            int pageCount = Integer.parseInt(pageText);

            
            if (pageCount < 1 || pageCount > 1000) {

                status1.setText(
                        "Status: Pages must be 1 to 1000.");

                return;
            }

           
            PrintJob job;

            if (type.equals("B&W")) {

                job = new MonoPrintJob(
                        id, name, pageCount);

            } else {

                job = new ColorPrintJob(
                        id, name, pageCount);
            }

          
            jobs.add(job);

            status1.setText(
                    "Status: Job added successfully!");

      
            jobId.clear();
            documentName.clear();
            pages.clear();

            printType.setValue("B&W");

        }

        catch (NumberFormatException ex) {

            status1.setText(
                    "Status: Pages must be an integer.");
        }
    }


    

    private void createForm2() {

        Label title = new Label(
                "Form 2: Print Job Records");

        Label minimumLabel =
                new Label("Minimum charge (Rs.):");

        minimumCharge = new TextField();

        minimumCharge.setPromptText("Enter amount");

        Button filter = new Button("Filter");

        Button showAll = new Button("Show All");

        records = new TextArea();

        records.setEditable(false);

        records.setPrefHeight(220);

        displayedJobs = new Label(
                "Displayed jobs: 0");

        totalCharge = new Label(
                "Total: Rs. 0");

        Button back = new Button("← Back");

        Button save = new Button("Save Records");

        Button load = new Button("Load Records");

        status2 = new Label("Status: Ready.");

        
        HBox filterBox = new HBox(10,
                minimumLabel,
                minimumCharge,
                filter,
                showAll);

        
        HBox summary = new HBox(30,
                displayedJobs,
                totalCharge);

      
        HBox buttons = new HBox(20,
                back, save, load);

        VBox root = new VBox(20,
                title,
                filterBox,
                records,
                summary,
                buttons,
                status2);

        root.setStyle("-fx-padding: 25;");

        
        back.setOnAction(e -> {

            minimumCharge.clear();

            window.setScene(scene1);

        });

        // CONNECT FILTER BUTTON
        filter.setOnAction(e -> filterJobs());

        // CONNECT SHOW ALL BUTTON
        showAll.setOnAction(e -> showAllJobs());

        // CONNECT SAVE BUTTON
        save.setOnAction(e -> saveJobs());

        // CONNECT LOAD BUTTON
        load.setOnAction(e -> loadJobs());

        scene2 = new Scene(root, 850, 550);
    }




    private void openForm2() {

        // Clear old filter
        minimumCharge.clear();

        // Display all records
        displayRecords(jobs);

        // Open second form
        window.setScene(scene2);
    }




    private void displayRecords(
            ArrayList<PrintJob> list) {

        records.clear();

        int total = 0;

        int count = 0;

        for (PrintJob job : list) {

           
            records.appendText(
                    job.toString() + "\n");

            
            total += job.getCharge();

            count++;
        }

        displayedJobs.setText(
                "Displayed jobs: " + count);

        totalCharge.setText(
                "Total: Rs. " + total);
    }


    

    private void filterJobs() {

        try {

            String text =
                    minimumCharge.getText().trim();

            if (text.isEmpty()) {

                status2.setText(
                        "Status: Enter minimum charge.");

                return;
            }

            int minimum = Integer.parseInt(text);

            if (minimum < 0) {

                status2.setText(
                        "Status: Charge cannot be negative.");

                return;
            }

            ArrayList<PrintJob> filtered =
                    new ArrayList<>();

            for (PrintJob job : jobs) {

                if (job.getCharge() >= minimum) {

                    filtered.add(job);
                }
            }
	filtered.sort(
    		Comparator.comparingInt(PrintJob::getCharge)
              .reversed()
		);


            displayRecords(filtered);

            status2.setText(
                    "Status: Filter applied.");

        }

        catch (NumberFormatException ex) {

            status2.setText(
                    "Status: Enter a valid integer.");
        }
    }


  

    private void showAllJobs() {

        minimumCharge.clear();

        displayRecords(jobs);

        status2.setText(
                "Status: Showing all jobs.");
    }




    private void saveJobs() {

        try (ObjectOutputStream out =
                new ObjectOutputStream(
                        new FileOutputStream(FILE_NAME))) {

            
            out.writeObject(jobs);

            status2.setText(
                    "Status: Records saved successfully.");

        }

        catch (IOException ex) {

            status2.setText(
                    "Status: Save failed: " +
                    ex.getMessage());
        }
    }
    private void loadJobs() {

        try (ObjectInputStream in =
                new ObjectInputStream(
                        new FileInputStream(FILE_NAME))) {

            // Read saved collection
            Object obj = in.readObject();

            if (!(obj instanceof ArrayList<?>)) {

                throw new IOException("Invalid file format.");
            }

            ArrayList<PrintJob> restored =
                    new ArrayList<>();

            ArrayList<?> saved =
                    (ArrayList<?>) obj;

            // Validate restored objects
            for (Object item : saved) {

                if (!(item instanceof PrintJob)) {

                    throw new IOException(
                            "Invalid print job data.");
                }

                restored.add((PrintJob) item);
            }

            // Replace old collection only after
            // successful deserialization
            jobs = restored;

            // Clear old filter
            minimumCharge.clear();

            // Refresh display
            displayRecords(jobs);

            status2.setText(
                    "Status: Records loaded successfully.");

        }

        catch (IOException |
               ClassNotFoundException ex) {

            status2.setText(
                    "Status: Load failed: " +
                    ex.getMessage());
        }
    }



    public static void main(String[] args) {

        launch(args);
    }
}
