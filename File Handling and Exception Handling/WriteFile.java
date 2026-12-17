
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("student.txt");

            fw.write("Ali\n");
            fw.write("Ahmed\n");
            fw.write("Abdul Rehman\n");

            fw.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
