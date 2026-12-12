
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ApiStorage {

    void saveApis(ArrayList<ApiDetails> apiList) {

        try {
            FileWriter writer = new FileWriter("apis.txt");

            for (ApiDetails api : apiList) {
                writer.write(api.apiName + "," + api.apiUrl + "\n");
            }

            writer.close();

            System.out.println("APIs saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving APIs!");
        }
    }

    ArrayList<ApiDetails> loadApis() {

        ArrayList<ApiDetails> apiList = new ArrayList<>();

        try {
            BufferedReader reader =
                    new BufferedReader(new FileReader("apis.txt"));

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", 2);

                if (data.length == 2) {
                    apiList.add(new ApiDetails(data[0], data[1]));
                }
            }

            reader.close();

        } catch (IOException e) {
            // File does not exist yet.
        }

        return apiList;
    }
}
