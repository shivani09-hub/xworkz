public class ContinentsWithLoop {
    public static void main(String[] args) {
        String[] continents = {
            "Asia", "Africa", "North America", "South America",
            "Antarctica", "Europe", "Australia"
        };

        System.out.println("Continents of the Earth (using for loop):");
        for (int i = 0; i < continents.length; i++) {
            System.out.println((i + 1) + ". " + continents[i]);
        }

        System.out.println("Total number of continents: " + continents.length);
    }
}
