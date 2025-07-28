public class GymEquipment {
    String name;
    String type;
    double weightInKg;
    double price;
    boolean isAdjustable;
    String brand;

    public GymEquipment(String name, String type, double weightInKg, double price, boolean isAdjustable, String brand) {
        this.name = name;
        this.type = type;
        this.weightInKg = weightInKg;
        this.price = price;
        this.isAdjustable = isAdjustable;
        this.brand = brand;
    }

    public void getEquipmentInfo() {
        System.out.println("Equipment Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Weight: " + weightInKg + " kg");
        System.out.println("Price: ₹" + price);
        System.out.println("Adjustable: " + isAdjustable);
        System.out.println("Brand: " + brand);
        System.out.println("----------------------------------");
    }
}
