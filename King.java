public class King {
    String name;
    String dynasty;
    String kingdom;
    int reignStartYear;
    int reignEndYear;
    boolean isWarrior;

    public King(String name, String dynasty, String kingdom, int reignStartYear, int reignEndYear, boolean isWarrior) {
        this.name = name;
        this.dynasty = dynasty;
        this.kingdom = kingdom;
        this.reignStartYear = reignStartYear;
        this.reignEndYear = reignEndYear;
        this.isWarrior = isWarrior;
    }

    public void getKingInfo() {
        System.out.println("Name: " + name);
        System.out.println("Dynasty: " + dynasty);
        System.out.println("Kingdom: " + kingdom);
        System.out.println("Reign: " + reignStartYear + " to " + reignEndYear);
        System.out.println("Warrior: " + isWarrior);
        System.out.println("----------------------------------------");
    }
}
