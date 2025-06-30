public class BangaloreAreas {
    public static void main(String[] args) {
        String[] areas = {
            "Koramangala",
            "Indiranagar",
            "Whitefield",
            "Marathahalli",
            "Jayanagar",
            "MG Road",
            "BTM Layout",
            "Rajajinagar",
            "Electronic City",
            "HSR Layout"
        };

        System.out.println("Total number of popular areas in Bangalore: " + areas.length);
        System.out.println("\nList of Areas:");

        for (String area : areas) {
            System.out.println(area);
        }
    }
}
