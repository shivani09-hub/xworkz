public class BarAlcoholMenu {

      static String JackDaniels = "Jack Daniel's";
    static String JohnnieWalker = "Johnnie Walker";
    static String Bacardi = "Bacardi";
    static String AbsolutVodka = "Absolut Vodka";
    static String Budweiser = "Budweiser";
    static String Kingfisher = "Kingfisher";
    static String Heineken = "Heineken";
    static String OldMonk = "Old Monk";
    static String Glenfiddich = "Glenfiddich";
    static String RoyalStag = "Royal Stag";

    public static void main(String[] args) {
        String[] alcohols = {
            JackDaniels, JohnnieWalker, Bacardi, AbsolutVodka, Budweiser,
            Kingfisher, Heineken, OldMonk, Glenfiddich, RoyalStag
        };
 //String[] alcohols = {
   //         "JackDaniels", "JohnnieWalker", "Bacardi", "AbsolutVodka", "Budweiser",
     //       "Kingfisher", "Heineken", "OldMonk", "Glenfiddich", "RoyalStag"
       // };



        System.out.println("Total number of alcohol brands in the bar: " + alcohols.length);
        for (String drink : alcohols) {
            System.out.println(drink);
        }
    }
}
