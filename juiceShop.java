public class JuiceShop {

    // Juices
    static String OrangeJuice = "Orange Juice";
    static String AppleJuice = "Apple Juice";
    static String MangoJuice = "Mango Juice";
    static String PineappleJuice = "Pineapple Juice";
    static String WatermelonJuice = "Watermelon Juice";
    static String GrapeJuice = "Grape Juice";
    static String PomegranateJuice = "Pomegranate Juice";
    static String LemonJuice = "Lemon Juice";
    static String CarrotJuice = "Carrot Juice";
    static String BeetrootJuice = "Beetroot Juice";

    public static void main(String[] args) {
        String[] juices = {
            OrangeJuice, AppleJuice, MangoJuice, PineappleJuice, WatermelonJuice,
            GrapeJuice, PomegranateJuice, LemonJuice, CarrotJuice, BeetrootJuice
        };
//String[] juices = {
            //"OrangeJuice", "AppleJuice", "MangoJuice", "PineappleJuice", "WatermelonJuice",
           // "GrapeJuice", "PomegranateJuice", "LemonJuice", "CarrotJuice", "BeetrootJuice"
       // };



        System.out.println("Total number of juices: " + juices.length);
        for (String item : juices) {
            System.out.println(item);
        }
    }
}
