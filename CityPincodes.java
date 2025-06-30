public class CityPincodes {
    public static void main(String[] args) {
        String[] cities = {
            "Mumbai", "Delhi", "Bengaluru", "Hyderabad", "Chennai",
            "Kolkata", "Pune", "Ahmedabad", "Jaipur", "Lucknow"
        };

        int[] pincodes = {
            400001, 110001, 560001, 500001, 600001,
            700001, 411001, 380001, 302001, 226001
        };

        System.out.println("Total number of cities: " + cities.length);
        System.out.println("City-wise PIN Codes:\n");

        for (int i = 0; i < cities.length; i++) {
            System.out.println(cities[i] + " - " + pincodes[i]);
        }
    }
}
