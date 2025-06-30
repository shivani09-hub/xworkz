public class Supermarket {
    public static void main(String[] args) {
        // 10 items in each category
        String[] iceCreams = {
            "Vanilla", "Chocolate", "Strawberry", "Butterscotch", "Mango", 
            "Pista", "Black Currant", "Coffee", "Kulfi", "Tender Coconut"
        };

        String[] perfumes = {
            "Dior", "Fogg", "Park Avenue", "Wild Stone", "Denver", 
            "AXE", "Engage", "Bella Vita", "Skinn", "Calvin Klein"
        };

        String[] chocolates = {
            "Dairy Milk", "KitKat", "Perk", "Munch", "5 Star", 
            "Milky Bar", "Snickers", "Toblerone", "Ferrero Rocher", "Galaxy"
        };

        String[] cosmetics = {
            "Lipstick", "Face Cream", "Eyeliner", "Compact Powder", "Foundation", 
            "Mascara", "Blush", "Nail Polish", "BB Cream", "Makeup Remover"
        };

        // Print category items manually (no loop)
        System.out.println("Supermarket Categories and Items:\n");

        System.out.println("Ice Creams: " +
            iceCreams[0] + ", " + iceCreams[1] + ", " + iceCreams[2] + ", " + iceCreams[3] + ", " +
            iceCreams[4] + ", " + iceCreams[5] + ", " + iceCreams[6] + ", " + iceCreams[7] + ", " +
            iceCreams[8] + ", " + iceCreams[9]);

        System.out.println("Perfumes: " +
            perfumes[0] + ", " + perfumes[1] + ", " + perfumes[2] + ", " + perfumes[3] + ", " +
            perfumes[4] + ", " + perfumes[5] + ", " + perfumes[6] + ", " + perfumes[7] + ", " +
            perfumes[8] + ", " + perfumes[9]);

        System.out.println("Chocolates: " +
            chocolates[0] + ", " + chocolates[1] + ", " + chocolates[2] + ", " + chocolates[3] + ", " +
            chocolates[4] + ", " + chocolates[5] + ", " + chocolates[6] + ", " + chocolates[7] + ", " +
            chocolates[8] + ", " + chocolates[9]);

        System.out.println("Cosmetics: " +
            cosmetics[0] + ", " + cosmetics[1] + ", " + cosmetics[2] + ", " + cosmetics[3] + ", " +
            cosmetics[4] + ", " + cosmetics[5] + ", " + cosmetics[6] + ", " + cosmetics[7] + ", " +
            cosmetics[8] + ", " + cosmetics[9]);

        // Print totals
        System.out.println("\nTotal number of Ice Creams: " + iceCreams.length);
        System.out.println("Total number of Perfumes: " + perfumes.length);
        System.out.println("Total number of Chocolates: " + chocolates.length);
        System.out.println("Total number of Cosmetics: " + cosmetics.length);

        int totalItems = iceCreams.length + perfumes.length + chocolates.length + cosmetics.length;
        System.out.println("\nTotal number of items in the supermarket: " + totalItems);
    }
}
