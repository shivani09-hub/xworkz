public class Weapon {
    int weaponId;
    String name;
    String type;
    double weight;
    String material;
    boolean isLethal;

    public Weapon(int weaponId, String name, String type, double weight, String material, boolean isLethal) {
        this.weaponId = weaponId;
        this.name = name;
        this.type = type;
        this.weight = weight;
        this.material = material;
        this.isLethal = isLethal;
    }

    public void displayInfo() {
        System.out.println("Weapon ID: " + weaponId);
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Material: " + material);
        System.out.println("Lethal: " + isLethal);
        System.out.println("-----------------------------------------");
    }
}
