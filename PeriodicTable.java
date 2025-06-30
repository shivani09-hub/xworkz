public class PeriodicTable {
    public static void main(String[] args) {
        String[] elements = {
            "Hydrogen (H)", "Helium (He)", "Lithium (Li)", "Beryllium (Be)", "Boron (B)",
            "Carbon (C)", "Nitrogen (N)", "Oxygen (O)", "Fluorine (F)", "Neon (Ne)",
            "Sodium (Na)", "Magnesium (Mg)", "Aluminium (Al)", "Silicon (Si)", "Phosphorus (P)",
            "Sulfur (S)", "Chlorine (Cl)", "Argon (Ar)", "Potassium (K)", "Calcium (Ca)"
        };

        System.out.println("Total number of elements listed: " + elements.length);
        System.out.println("\nFirst 20 Elements of the Periodic Table:");

        for (String element : elements) {
            System.out.println(element);
        }
    }
}
