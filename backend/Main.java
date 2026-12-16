
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ApiManager manager = new ApiManager();
        ApiMonitor monitor = new ApiMonitor();
        ApiHistory history = new ApiHistory();

        while (true) {

            System.out.println("\n========== API SENTINEL ==========");
            System.out.println("1. Add API");
            System.out.println("2. View APIs");
            System.out.println("3. Search API");
            System.out.println("4. Delete API");
            System.out.println("5. Check API Status");
            System.out.println("6. View API History");
            System.out.println("7. Generate Health Report");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter API Name: ");
                    String name = sc.nextLine();

                    if (name.trim().isEmpty()) {
                        System.out.println("API Name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter API URL: ");
                    String url = sc.nextLine();

                    if (url.trim().isEmpty()) {
                        System.out.println("API URL cannot be empty!");
                        break;
                    }

                    try {
                        java.net.URI uri = new java.net.URI(url.trim());

                        String scheme = uri.getScheme();

                        if (scheme == null ||
                            (!scheme.equalsIgnoreCase("http") &&
                             !scheme.equalsIgnoreCase("https")) ||
                            uri.getHost() == null) {

                            System.out.println("Invalid API URL! Enter a valid HTTP or HTTPS URL.");
                            break;
                        }

                    } catch (java.net.URISyntaxException e) {
                        System.out.println("Invalid API URL! Enter a valid URL.");
                        break;
                    }

                    manager.addApi(name, url);
                    break;

                case 2:
                    manager.displayApis();
                    break;

                case 3:
                    System.out.print("Enter API Name to search: ");
                    String searchName = sc.nextLine();

                    manager.searchApi(searchName);
                    break;

                case 4:
                    System.out.print("Enter API Name to delete: ");
                    String deleteName = sc.nextLine();

                    manager.deleteApi(deleteName);
                    break;

                case 5:
                    System.out.print("Enter API URL to check: ");
                    String apiUrl = sc.nextLine();

                    monitor.checkApi(apiUrl);
                    break;

                case 6:
                    history.displayHistory();
                    break;

                case 7:
                    history.generateHealthReport();
                    break;

                case 8:
                    System.out.println("Thank you for using API Sentinel!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
