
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
    int successful = 0;
    int redirects = 0;
    int clientErrors = 0;
    int serverErrors = 0;
    int connectionFailures = 0;

    long totalResponseTime = 0;
    int responseCount = 0;

    try {
        BufferedReader reader =
                new BufferedReader(new FileReader("history.txt"));

        String line;

        while ((line = reader.readLine()) != null) {

            total++;

            if (line.contains("Result: SUCCESS") ||
                line.contains("Result: WORKING")) {
                successful++;

            } else if (line.contains("Result: REDIRECT")) {
                redirects++;

            } else if (line.contains("Result: CLIENT ERROR")) {
                clientErrors++;

            } else if (line.contains("Result: SERVER ERROR")) {
                serverErrors++;

            } else if (line.contains("Result: NOT WORKING")) {
                connectionFailures++;
            }

            int start = line.indexOf("Response Time: ") + 15;
            int end = line.indexOf(" ms");

            if (start >= 15 && end > start) {
                long time = Long.parseLong(
                        line.substring(start, end));

                if (time > 0) {
                    totalResponseTime += time;
                    responseCount++;
                }
            }
        }

        reader.close();

        System.out.println("\n========== API HEALTH REPORT ==========");
        System.out.println("Total API Checks: " + total);
        System.out.println("Successful Checks: " + successful);
        System.out.println("Redirect Checks: " + redirects);
        System.out.println("Client Errors: " + clientErrors);
        System.out.println("Server Errors: " + serverErrors);
        System.out.println("Connection Failures: " + connectionFailures);

        if (responseCount > 0) {
            System.out.println("Average Response Time: "
                    + (totalResponseTime / responseCount) + " ms");
        } else {
            System.out.println("Average Response Time: N/A");
        }

        System.out.println("=======================================");

    } catch (Exception e) {
        System.out.println("Unable to generate report!");
    }
}
}