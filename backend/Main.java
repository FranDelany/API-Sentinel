public class Main {
    public static void main(String[] args) {

        ApiDetails api1 = new ApiDetails(
            "Login API",
            "https://example.com/login"
        );

        ApiDetails api2 = new ApiDetails(
            "Products API",
            "https://example.com/products"
        );

        System.out.println("API 1");
        System.out.println("Name: " + api1.apiName);
        System.out.println("URL: " + api1.apiUrl);

        System.out.println();

        System.out.println("API 2");
        System.out.println("Name: " + api2.apiName);
        System.out.println("URL: " + api2.apiUrl);
    }
}