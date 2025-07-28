public class Hairclip {
    String material;
    String color;
    double length;
    String clipType;
    boolean isDecorative;
    double price;
    String brand;

    public Hairclip(String material, String color, double length, String clipType, boolean isDecorative, double price, String brand) {
        this.material = material;
        this.color = color;
        this.length = length;
        this.clipType = clipType;
        this.isDecorative = isDecorative;
        this.price = price;
        this.brand = brand;
    }

    public void getHairclipInfo() {
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Length: " + length + " cm");
        System.out.println("Type: " + clipType);
        System.out.println("Decorative: " + isDecorative);
        System.out.println("Price: ₹" + price);
        System.out.println("Brand: " + brand);
        System.out.println("----------------------------------");
    }
}
