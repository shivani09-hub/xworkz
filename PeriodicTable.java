public class PeriodicTable {
 static String Hydrogen= "Hydrogen (H)";
    static String Helium= "Helium (He)";
    static String Lithium= "Lithium (Li)";
    static String Beryllium= "Beryllium (Be)";
    static String Boron= "Boron (B)";
    static String Carbon= "Carbon (C)";
    static String Nitrogen= "Nitrogen (N)";
    static String Oxygen= "Oxygen (O)";
    static String Fluorine= "Fluorine (F)";
    static String Neon= "Neon (Ne)";
    static String Sodium= "Sodium (Na)";
    static String Magnesium= "Magnesium (Mg)";
    static String Aluminium= "Aluminium (Al)";
    static String Silicon= "Silicon (Si)";
    static String Phosphorus= "Phosphorus (P)";
    static String Sulfur= "Sulfur (S)";
    static String Chlorine= "Chlorine (Cl)";
    static String Argon= "Argon (Ar)";
    static String Potassium= "Potassium (K)";
    static String Calcium= "Calcium (Ca)";
    public static void main(String[] args) {
        String[] elements = {Hydrogen, Helium, Lithium, Beryllium, Boron,
            Carbon, Nitrogen, Oxygen, Fluorine, Neon,
            Sodium, Magnesium, Aluminium, Silicon, Phosphorus,
            Sulfur, Chlorine, Argon, Potassium, Calcium};

           // "Hydrogen (H)", "Helium (He)", "Lithium (Li)", "Beryllium (Be)", "Boron (B)",
            //"Carbon (C)", "Nitrogen (N)", "Oxygen (O)", "Fluorine (F)", "Neon (Ne)",
          //  "Sodium (Na)", "Magnesium (Mg)", "Aluminium (Al)", "Silicon (Si)", "Phosphorus (P)",
         //   "Sulfur (S)", "Chlorine (Cl)", "Argon (Ar)", "Potassium (K)", "Calcium (Ca)"
       // };

        System.out.println("Total number of elements listed: " + elements.length);
        System.out.println("\nFirst 20 Elements of the Periodic Table:");

        for (String element : elements) {
            System.out.println(element);
        }
    }
}
