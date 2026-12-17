
import java.io.File;
import java.io.IOException;

public class CreateFile {
    public static void main(String[] args) {

        try {
            File f = new File("student.txt");

            if (f.createNewFile()) {
                System.out.println("File created!");
            } else {
                System.out.println("File already exists.");
            }

        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}
