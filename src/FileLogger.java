import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileLogger {//problem 4

    public void writeLog(String filename, String message) {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(filename, true));
            writer.println(new java.util.Date() + ": " + message);
            throw new RuntimeException("Simulated write error");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            if (writer != null) {
                writer.close();
            }
            System.out.println("Logger closed.");
        }
    }
}
