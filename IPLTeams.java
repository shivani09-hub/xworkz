public class IPLTeams {
    public static void main(String[] args) {
        // Array of IPL team names
        String[] teams = {
            "Chennai Super Kings", "Mumbai Indians", "Royal Challengers Bangalore",
            "Kolkata Knight Riders", "Sunrisers Hyderabad", "Delhi Capitals",
            "Rajasthan Royals", "Punjab Kings", "Lucknow Super Giants", "Gujarat Titans"
        };

        // Print all team names in a single sentence
        System.out.println("IPL Teams: " + teams[0] + ", " + teams[1] + ", " + teams[2] + ", " + teams[3] + ", " +
                           teams[4] + ", " + teams[5] + ", " + teams[6] + ", " + teams[7] + ", " + teams[8] + ", " +
                           teams[9]);

        // Total teams
        System.out.println("Total number of IPL teams: " + teams.length);
    }
}
