public class Flower {
    int id;
    String name;
    String color;
    String scent;
    boolean isMedicinal;
    int petalCount;

    public Flower(int id, String name, String color, String scent, boolean isMedicinal, int petalCount) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.scent = scent;
        this.isMedicinal = isMedicinal;
        this.petalCount = petalCount;
    }

    public void getFlowerInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Color: " + color);
        System.out.println("Scent: " + scent);
        System.out.println("Medicinal: " + isMedicinal);
        System.out.println("Petal Count: " + petalCount);
        System.out.println("----------------------------------------");
    }
}
