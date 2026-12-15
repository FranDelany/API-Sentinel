
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ApiHistory {

    // Save API monitoring history
    void saveHistory(String apiUrl, int statusCode,
                     long responseTime, String result) {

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

    // Display API monitoring history
    void displayHistory() {

        try {
            BufferedReader reader =
                    new BufferedReader(new FileReader("history.txt"));

            String line;
            boolean found = false;

            System.out.println("\n========== API HISTORY ==========");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                found = true;
            }

            reader.close();

            if (!found) {
                System.out.println("No history available!");
            }

            System.out.println("=================================");

        } catch (IOException e) {
            System.out.println("No history available!");
        }
    }

void generateHealthReport() {

    int total = 0;
    int working = 0;
    int failed = 0;
    long totalResponseTime = 0;

    try {
        BufferedReader reader =
                new BufferedReader(new FileReader("history.txt"));

        String line;

        while ((line = reader.readLine()) != null) {

            total++;

            if (line.contains("Result: WORKING")) {
                working++;
            } else {
                failed++;
            }

            int start = line.indexOf("Response Time: ") + 15;
            int end = line.indexOf(" ms");

            if (start >= 15 && end > start) {
                long time = Long.parseLong(line.substring(start, end));
                totalResponseTime += time;
            }
        }

        reader.close();

        System.out.println("\n========== API HEALTH REPORT ==========");
        System.out.println("Total API Checks: " + total);
        System.out.println("Successful Checks: " + working);
        System.out.println("Failed Checks: " + failed);

        if (total > 0) {
            System.out.println("Average Response Time: "
                    + (totalResponseTime / total) + " ms");
        }

        System.out.println("=======================================");

    } catch (Exception e) {
        System.out.println("Unable to generate report!");
    }
}

}
