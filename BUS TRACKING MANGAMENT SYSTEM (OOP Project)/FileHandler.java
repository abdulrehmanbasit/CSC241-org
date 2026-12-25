import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileHandler {

    private File file;

    public FileHandler(String fileName) {
        file = new File(fileName);
    }

    public FileHandler() {
        this("buses.txt");
    }

    public void saveBuses(ArrayList<Bus> buses) throws BusException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Bus bus : buses) {
                writer.write(bus.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new BusException("Unable to save file: " + file.getName());
        }
    }

    public ArrayList<Bus> loadBuses() throws BusException {
        ArrayList<Bus> buses = new ArrayList<Bus>();

        if (!file.exists()) {
            return buses;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;   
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