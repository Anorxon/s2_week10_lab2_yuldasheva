import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class StudentFileWriter {//problem 3
    public static void main(String[] args) {
        File file = new File("students.txt");

        if (file.exists()) {
            System.out.println("Warning: students.txt already exists. Overwriting...");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("Ali Karimov 3.85 ComputerScience");
            writer.println("Sarah Smith 3.90 Mathematics");
            writer.println("John Doe 3.50 History");
            writer.println("Elena Gilbert 3.75 Biology");
            writer.println("Marcus Aurelius 4.00 Philosophy");
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}
