public class Jewellery {
    String type;
    String material;
    double weightInGrams;
    double price;
    boolean isHallmarked;
    String design;

    public Jewellery(String type, String material, double weightInGrams, double price, boolean isHallmarked, String design) {
        this.type = type;
        this.material = material;
        this.weightInGrams = weightInGrams;
        this.price = price;
        this.isHallmarked = isHallmarked;
        this.design = design;
    }

    public void getJewelleryInfo() {
        System.out.println("Type: " + type);
        System.out.println("Material: " + material);
        System.out.println("Weight: " + weightInGrams + " grams");
        System.out.println("Price: ₹" + price);
        System.out.println("Hallmarked: " + isHallmarked);
        System.out.println("Design: " + design);
        System.out.println("----------------------------------");
    }
}
