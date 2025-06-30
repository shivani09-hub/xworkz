public class Tourism {
    public static void main(String[] args) {
        // Hill Stations
        String[] hillStations = {
            "Manali", "Shimla", "Ooty", "Munnar", "Darjeeling",
            "Nainital", "Coorg", "Mussoorie", "Kodaikanal", "Gulmarg"
        };

        // Beaches
        String[] beaches = {
            "Goa", "Marina Beach", "Varkala", "Kovalam", "Baga Beach",
            "Puri Beach", "Gokarna", "Alibaug", "Radhanagar", "Digha"
        };

        // Historical Places
        String[] historicalPlaces = {
            "Hampi", "Red Fort", "Qutub Minar", "Ajanta Caves", "Charminar",
            "Fatehpur Sikri", "Konark Sun Temple", "Sanchi Stupa", "Gateway of India", "Jallianwala Bagh"
        };

        // Wildlife Sanctuaries
        String[] wildlife = {
            "Jim Corbett", "Kaziranga", "Sundarbans", "Gir Forest", "Bandipur",
            "Periyar", "Ranthambore", "Kanha", "Nagarhole", "Sariska"
        };

        // Display tourism info
        System.out.println("========== Tourism Categories ==========\n");

        System.out.println("1. Hill Stations (" + hillStations.length + " places):");
        for (String place : hillStations) {
            System.out.println("- " + place);
        }

        System.out.println("\n2. Beaches (" + beaches.length + " places):");
        for (String place : beaches) {
            System.out.println("- " + place);
        }

        System.out.println("\n3. Historical Places (" + historicalPlaces.length + " places):");
        for (String place : historicalPlaces) {
            System.out.println("- " + place);
        }

        System.out.println("\n4. Wildlife Sanctuaries (" + wildlife.length + " places):");
        for (String place : wildlife) {
            System.out.println("- " + place);
        }

        // Total number of places
        int total = hillStations.length + beaches.length + historicalPlaces.length + wildlife.length;
        System.out.println("\nTotal number of tourist places: " + total);
    }
}
