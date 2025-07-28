public class Politician {
    int id;
    String name;
    String party;
    String position;
    String constituency;
    int age;
    boolean isActive;

    public Politician(int id, String name, String party, String position, String constituency, int age, boolean isActive) {
        this.id = id;
        this.name = name;
        this.party = party;
        this.position = position;
        this.constituency = constituency;
        this.age = age;
        this.isActive = isActive;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Party: " + party);
        System.out.println("Position: " + position);
        System.out.println("Constituency: " + constituency);
        System.out.println("Age: " + age);
        System.out.println("Currently Active: " + isActive);
        System.out.println("-------------------------------------");
    }
}
