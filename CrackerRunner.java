public class CrackerRunner {
    public static void main(String[] args) {
        Cracker cracker1 = new Cracker(1, "Flowerpot", "Sparkler", "Gold", 50.0, false);
        Cracker cracker2 = new Cracker(2, "Bijli Bomb", "Sound", "Red", 10.0, true);
        Cracker cracker3 = new Cracker(3, "Rocket", "Aerial", "Multicolor", 80.0, true);
        Cracker cracker4 = new Cracker(4, "Chakri", "Spinner", "Silver", 40.0, false);
        Cracker cracker5 = new Cracker(5, "Garland", "Chain Bomb", "Black", 120.0, true);

        cracker1.getCrackerInfo();
        cracker2.getCrackerInfo();
        cracker3.getCrackerInfo();
        cracker4.getCrackerInfo();
        cracker5.getCrackerInfo();
    }
}
