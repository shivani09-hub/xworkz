public class Karate {
    int id;
    String style;
    String location;
    String instructorName;
    double monthlyFee;
    boolean isCompetitionLevel;

    public Karate(int id, String style, String location, String instructorName, double monthlyFee, boolean isCompetitionLevel) {
        this.id = id;
        this.style = style;
        this.location = location;
        this.instructorName = instructorName;
        this.monthlyFee = monthlyFee;
        this.isCompetitionLevel = isCompetitionLevel;
    }

    public void getKarateInfo() {
        System.out.println("ID: " + id);
        System.out.println("Style: " + style);
        System.out.println("Location: " + location);
        System.out.println("Instructor: " + instructorName);
        System.out.println("Monthly Fee: ₹" + monthlyFee);
        System.out.println("Competition Level: " + isCompetitionLevel);
        System.out.println("-------------------------------------");
    }
}
