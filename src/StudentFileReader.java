import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudentFileReader {//problem 3
    public void readAndDisplay(String fileName) {
        File file = new File(fileName);
        int studentCount = 0;
        System.out.printf("%-20s %-8s %-15s%n", "Name", "GPA", "Major");
        System.out.println("--------------------------------------------");

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                String firstName = scanner.next();
                String lastName = scanner.next();
                double gpa = scanner.nextDouble();
                String major = scanner.next();
                System.out.printf("%-20s %-8.2f %-15s%n", (firstName + " " + lastName), gpa, major);
                studentCount++;
            }

            System.out.println("--------------------------------------------");
            System.out.println("Total students: " + studentCount);

        } catch (FileNotFoundException e) {
            System.out.println("Error: The file '" + fileName + "' was not found.");
        }
    }
}