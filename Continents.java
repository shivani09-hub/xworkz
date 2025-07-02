public class Continents {
static String Asia="asia";
static String Africa="AFRICA";

static String NorthAmerica="NORTHAMERICA";

static String SouthAmerica="SOUTHAMERICA";

static String Antarctica="ANTARTICA";
static String Europe="EUROPA";

static String Australia="AUSTRALIA";



    public static void main(String[] args) {
        String[] continents = {Asia,Africa,NorthAmerica,SouthAmerica,Antarctica,Europe,Australia};

            //"Asia", "Africa", "North America", "South America",
           // "Antarctica", "Europe", "Australia"};

        System.out.println("Total number of continents: " + continents.length);

        for (String continent : continents) {
            System.out.println(continent);
        }
    }
}
