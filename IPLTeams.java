public class IPLTeams {
static String ChennaiSuperKings="CHENNAISUPER KING";
static String MumbaiIndians="MUMBAIINDIANS";
static String RoyalChallengersBangalore="ROYALCHALLENGERBANGLORE";
static String KolkataKnightRiders="KOLKATANKNIGHTRIFERS";
static String SunrisersHyderabad="SUNRISEHYDERBAD";
static String DelhiCapitals="DELHICAPITALS";
static String RajasthanRoyals="RAJASTANROYALS";
static String PunjabKings="PANJABNKINGS";
static String LucknowSuperGiants="LUCKNOWSUPERGIANS";
static String GujaratTitans="CGUJARATIATANS";


    public static void main(String[] args) {
        String[] teams = {ChennaiSuperKings,MumbaiIndians,RoyalChallengersBangalore,KolkataKnightRiders,SunrisersHyderabad,DelhiCapitals,RajasthanRoyals, PunjabKings,LucknowSuperGiants,GujaratTitans};


            //"Chennai Super Kings", "Mumbai Indians", "Royal Challengers Bangalore",
            //"Kolkata Knight Riders", "Sunrisers Hyderabad", "Delhi Capitals",
            //"Rajasthan Royals", "Punjab Kings", "Lucknow Super Giants", "Gujarat Titans"
        //};

        System.out.println("Total number of IPL teams: " + teams.length);

        for (String team : teams) {
            System.out.println(team);
        }
    }
}
