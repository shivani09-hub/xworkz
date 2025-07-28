public class Hat {
    int hatId;
    String type;
    String color;
    String size;
    boolean isUnisex;
    double price;

    public Hat(int hatId, String type, String color, String size, boolean isUnisex, double price) {
        this.hatId = hatId;
        this.type = type;
        this.color = color;
        this.size = size;
        this.isUnisex = isUnisex;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Hat ID: " + hatId);
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Size: " + size);
        System.out.println("Unisex: " + isUnisex);
        System.out.println("Price: ₹" + price);
        System.out.println("--------------------------------------");
    }
}
