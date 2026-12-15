
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiMonitor {

    void checkApi(String apiUrl) {

        try {
            URL url = new URL(apiUrl);

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            long startTime = System.currentTimeMillis();

            int statusCode = connection.getResponseCode();

            long endTime = System.currentTimeMillis();

            long responseTime = endTime - startTime;

            String result;

            System.out.println("Status Code: " + statusCode);
            System.out.println("Response Time: " + responseTime + " ms");

            if (statusCode >= 200 && statusCode < 300) {
                result = "WORKING";
                System.out.println("API Status: WORKING");
            } else {
                result = "NOT WORKING";
                System.out.println("API Status: NOT WORKING");
            }

            ApiHistory history = new ApiHistory();

            history.saveHistory(apiUrl, statusCode, responseTime, result);

            connection.disconnect();

       } catch (Exception e) {

    System.out.println("API Connection Failed!");
    System.out.println("Error: " + e.getMessage());

    ApiHistory history = new ApiHistory();

    history.saveHistory(apiUrl, 0, 0, "NOT WORKING");
}
    }
}
