
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiMonitor {

    void checkApi(String apiUrl) {
        HttpURLConnection connection = null;

        try {
            URL url = new URL(apiUrl);

           connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setInstanceFollowRedirects(false);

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

    result = "SUCCESS";
    System.out.println("API Status: SUCCESS");

} else if (statusCode >= 300 && statusCode < 400) {

    result = "REDIRECT";
    System.out.println("API Status: REDIRECT");

} else if (statusCode >= 400 && statusCode < 500) {

    result = "CLIENT ERROR";
    System.out.println("API Status: CLIENT ERROR");

} else if (statusCode >= 500 && statusCode < 600) {

    result = "SERVER ERROR";
    System.out.println("API Status: SERVER ERROR");

} else {

    result = "UNKNOWN";
    System.out.println("API Status: UNKNOWN");
}

            ApiHistory history = new ApiHistory();

            history.saveHistory(apiUrl, statusCode, responseTime, result);


      } catch (Exception e) {

    System.out.println("API Connection Failed!");
    System.out.println("Error: " + e.getMessage());

    ApiHistory history = new ApiHistory();

    history.saveHistory(apiUrl, 0, 0, "NOT WORKING");

} finally {

    if (connection != null) {
        connection.disconnect();
    }
}
    }
}
