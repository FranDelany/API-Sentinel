
import java.util.ArrayList;

public class ApiManager {

    ArrayList<ApiDetails> apiList;
    ApiStorage storage = new ApiStorage();

    // Load saved APIs when program starts
    ApiManager() {
        apiList = storage.loadApis();
    }

    // Add API
void addApi(String name, String url) {

    for (ApiDetails api : apiList) {

        if (api.apiName.equalsIgnoreCase(name) ||
            api.apiUrl.equalsIgnoreCase(url)) {

            System.out.println("API already exists!");
            return;
        }
    }

    ApiDetails api = new ApiDetails(name, url);
    apiList.add(api);

    storage.saveApis(apiList);

    System.out.println("API added successfully!");
}

    // View all APIs
    void displayApis() {
        if (apiList.isEmpty()) {
            System.out.println("No APIs added yet!");
            return;
        }

        for (int i = 0; i < apiList.size(); i++) {
            ApiDetails api = apiList.get(i);

            System.out.println("API Name: " + api.apiName);
            System.out.println("API URL: " + api.apiUrl);
            System.out.println("----------------------");
        }
    }

    // Search API
    void searchApi(String name) {
        for (ApiDetails api : apiList) {
            if (api.apiName.equalsIgnoreCase(name)) {
                System.out.println("API Found!");
                System.out.println("Name: " + api.apiName);
                System.out.println("URL: " + api.apiUrl);
                return;
            }
        }

        System.out.println("API not found!");
    }

    // Delete API
    void deleteApi(String name) {
        for (int i = 0; i < apiList.size(); i++) {
            if (apiList.get(i).apiName.equalsIgnoreCase(name)) {
                apiList.remove(i);

                storage.saveApis(apiList);

                System.out.println("API deleted successfully!");
                return;
            }
        }

        System.out.println("API not found!");
    }
}
