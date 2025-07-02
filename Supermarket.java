public class Supermarket {

    // Ice Creams
    static String Vanilla = "Vanilla";
    static String Chocolate = "Chocolate";
    static String Strawberry = "Strawberry";
    static String Butterscotch = "Butterscotch";
    static String Mango = "Mango";
    static String BlackCurrant = "Black Currant";
    static String Pista = "Pista";
    static String Kulfi = "Kulfi";
    static String ChocoChips = "Choco Chips";
    static String TenderCoconut = "Tender Coconut";

    // Perfumes
    static String Dior = "Dior";
    static String Fogg = "Fogg";
    static String ParkAvenue = "Park Avenue";
    static String WildStone = "Wild Stone";
    static String Denver = "Denver";
    static String AXE = "AXE";
    static String Skinn = "Skinn";
    static String BellaVita = "Bella Vita";
    static String Engage = "Engage";
    static String CalvinKlein = "Calvin Klein";

    // Groceries
    static String Rice = "Rice";
    static String Wheat = "Wheat";
    static String Sugar = "Sugar";
    static String Salt = "Salt";
    static String Oil = "Oil";
    static String Dal = "Dal";
    static String Tea = "Tea";
    static String Spices = "Spices";
    static String Flour = "Flour";
    static String Biscuits = "Biscuits";

    // Cosmetics
    static String Lipstick = "Lipstick";
    static String FaceCream = "Face Cream";
    static String Foundation = "Foundation";
    static String CompactPowder = "Compact Powder";
    static String Eyeliner = "Eyeliner";
    static String Mascara = "Mascara";
    static String Blush = "Blush";
    static String NailPolish = "Nail Polish";
    static String BBCream = "BB Cream";
    static String MakeupRemover = "Makeup Remover";

    public static void main(String[] args) {
        String[] iceCreams = {Vanilla, Chocolate, Strawberry, Butterscotch, Mango, BlackCurrant, Pista, Kulfi, ChocoChips, TenderCoconut};
        String[] perfumes = {Dior, Fogg, ParkAvenue, WildStone, Denver, AXE, Skinn, BellaVita, Engage, CalvinKlein};
        String[] groceries = {Rice, Wheat, Sugar, Salt, Oil, Dal, Tea, Spices, Flour, Biscuits};
        String[] cosmetics = {Lipstick, FaceCream, Foundation, CompactPowder, Eyeliner, Mascara, Blush, NailPolish, BBCream, MakeupRemover};

        
        System.out.println("total no of icecream:"+iceCreams.length);
        for (String item : iceCreams) {
            System.out.println(item);
        }

        System.out.println("total no of perfume:"+perfumes.length );
        for (String item : perfumes) {
            System.out.println(item);
        }

        System.out.println("total no of groceries:"+groceries.length);
        for (String item : groceries) {
            System.out.println(item);
        }

        System.out.println("total no of groceries:"+cosmetics.length);
        for (String item : cosmetics) {
            System.out.println(item);
        }

            }
}
