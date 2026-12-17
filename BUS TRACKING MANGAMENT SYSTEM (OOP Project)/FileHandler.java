import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * FileHandler reads and writes the buses.txt file.
 * Format: one bus per line, fields separated by |
 * Example: ABC-123|Ali Khan|03001234567|Lahore-Islamabad|Faisalabad|On Time
 */
public class FileHandler {

    private File file;

    // Constructor 1: choose the file name
    public FileHandler(String fileName) {
        file = new File(fileName);
    }

    // Constructor 2 (overloaded): default file name
    public FileHandler() {
        this("buses.txt");
    }

    // Writes ALL buses to the file (overwrites old content)
    public void saveBuses(ArrayList<Bus> buses) throws BusException {
        // try-with-resources closes the writer automatically
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Bus bus : buses) {
                writer.write(bus.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new BusException("Unable to save file: " + file.getName());
        }
    }

    // Reads all buses from the file and returns them in an ArrayList
    public ArrayList<Bus> loadBuses() throws BusException {
        ArrayList<Bus> buses = new ArrayList<Bus>();

        // First run: file does not exist yet, so there is nothing to load
        if (!file.exists()) {
            return buses;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;   // skip blank lines
                }

                String[] parts = line.split("\\|");
                if (parts.length != 6) {
                    throw new BusException("File is damaged at line " + lineNumber + ".");
                }

                try {
                    Driver driver = new Driver(parts[1], parts[2]);
                    Bus bus = new Bus(parts[0], driver, parts[3], parts[4], parts[5]);
                    buses.add(bus);
                } catch (IllegalArgumentException e) {
                    throw new BusException("Invalid data at line " + lineNumber + ".");
                }
            }
        } catch (IOException e) {
            throw new BusException("Unable to read file: " + file.getName());
        }

        return buses;
    }
}