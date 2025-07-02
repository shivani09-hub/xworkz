public class BangaloreAreas {
   static String kgf = "KGF";
    static String Koramangala = "KORAMANAGALA";
    static String Indiranagar = "INDIRANAGAR";
    static String Whitefield= "WHITEFEILD";
    static String Marathahalli = "MSRTHAHALLI";
    static String Jayanagar = "JAYANAGAR";
    static String MGRoad = "MGROAD";
     static String BTMLayout = "BTM LAYOUT";
     static String Rajajinagar = "RAJAJINAGAR";
     static String ElectronicCity = "ELECTRONIC CITY";
     static String HSRLayout = "HSR LAYOUT";

 

    public static void main(String[] args) {
          String[] areas = {Koramangala,Indiranagar,Whitefield,Marathahalli,Jayanagar,MGRoad,BTMLayout,Rajajinagar,ElectronicCity,HSRLayout};

        System.out.println("Total number of popular areas in Bangalore: " + areas.length);
        System.out.println("\nList of Areas:");

        for (String area : areas) {
            System.out.println(area);
        }
    }
}
