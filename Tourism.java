public class Tourism {
    public static void main(String[] args) {
        // 10 destinations in each tourism category
        String[] hillStations = {
            "Ooty", "Manali", "Shimla", "Munnar", "Darjeeling",
            "Nainital", "Kodaikanal", "Mussoorie", "Coorg", "Gulmarg"
        };

        String[] beaches = {
            "Goa", "Marina Beach", "Varkala", "Radhanagar", "Kovalam",
            "Gokarna", "Alibaug", "Digha", "Baga Beach", "Puri Beach"
        };

        String[] historicalPlaces = {
            "Hampi", "Ajanta Caves", "Fatehpur Sikri", "Red Fort", "Qutub Minar",
            "Konark Temple", "Gateway of India", "Jallianwala Bagh", "Sanchi Stupa", "Charminar"
        };

        String[] wildlifeSanctuaries = {
            "Jim Corbett", "Sundarbans", "Kaziranga", "Gir Forest", "Ranthambore",
            "Bandipur", "Periyar", "Nagarhole", "Sariska", "Kanha National Park"
        };

        // Printing all categories and their destinations
        System.out.println("Popular Tourism Categories and Destinations:\n");

       System.out.println("hillstations are:" +hillStations.length);
	for(String hillstations : hillStations)
	
System.out.println("Beaches are:"beaches +.length);
	for(String Beaches : beaches)


        System.out.println("Historical Places: " +
            historicalPlaces[0] + ", " + historicalPlaces[1] + ", " + historicalPlaces[2] + ", " + historicalPlaces[3] + ", " +
            historicalPlaces[4] + ", " + historicalPlaces[5] + ", " + historicalPlaces[6] + ", " + historicalPlaces[7] + ", " +
            historicalPlaces[8] + ", " + historicalPlaces[9]);

        System.out.println("Wildlife Sanctuaries: " +
            wildlifeSanctuaries[0] + ", " + wildlifeSanctuaries[1] + ", " + wildlifeSanctuaries[2] + ", " + wildlifeSanctuaries[3] + ", " +
            wildlifeSanctuaries[4] + ", " + wildlifeSanctuaries[5] + ", " + wildlifeSanctuaries[6] + ", " + wildlifeSanctuaries[7] + ", " +
            wildlifeSanctuaries[8] + ", " + wildlifeSanctuaries[9]);

        // Print totals
       
        System.out.println("Total number of Historical Places: " + historicalPlaces.length);
        System.out.println("Total number of Wildlife Sanctuaries: " + wildlifeSanctuaries.length);

        int totalDestinations = hillStations.length + beaches.length + historicalPlaces.length + wildlifeSanctuaries.length;
        System.out.println("\nTotal number of tourism destinations: " + totalDestinations);
    }
}
