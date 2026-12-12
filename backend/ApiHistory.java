
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ApiHistory {

    void saveHistory(String apiUrl, int statusCode, long responseTime, String result) {

        try {
            FileWriter writer = new FileWriter("history.txt", true);

            writer.write(
                "API URL: " + apiUrl +
                " | Status Code: " + statusCode +
                " | Response Time: " + responseTime + " ms" +
                " | Result: " + result +
                " | Date: " + LocalDateTime.now() + "\n"
            );

            writer.close();

            System.out.println("API history saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving API history!");
        }
    }
}
