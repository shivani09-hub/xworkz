public class Coin {
    String material;
    double diameterInMM;
    double weightInGrams;
    String country;
    int year;
    boolean isCommemorative;

    public Coin(String material, double diameterInMM, double weightInGrams, String country, int year, boolean isCommemorative) {
        this.material = material;
        this.diameterInMM = diameterInMM;
        this.weightInGrams = weightInGrams;
        this.country = country;
        this.year = year;
        this.isCommemorative = isCommemorative;
    }

    public void getCoinInfo() {
        System.out.println("Material: " + material);
        System.out.println("Diameter: " + diameterInMM + " mm");
        System.out.println("Weight: " + weightInGrams + " grams");
        System.out.println("Country: " + country);
        System.out.println("Year: " + year);
        System.out.println("Is Commemorative: " + isCommemorative);
        System.out.println("----------------------------------");
    }
}
