public class HillStationResorts {

    
    static String ClubMahindraManali = "Club Mahindra Manali";
    static String TheOberoiShimla = "The Oberoi Shimla";
    static String SterlingOoty = "Sterling Ooty";
    static String TheMunnarQueen = "The Munnar Queen";
    static String MayfairDarjeeling = "Mayfair Darjeeling";
    static String ShervaniNainital = "Shervani Nainital";
    static String CoorgWildernessResort = "Coorg Wilderness Resort";
    static String JWMarriottMussoorie = "JW Marriott Mussoorie";
    static String KodaiResorts = "Kodai Resorts";
    static String TheKhyberGulmarg = "The Khyber Gulmarg";

    public static void main(String[] args) {
        String[] resorts = {
            ClubMahindraManali, TheOberoiShimla, SterlingOoty, TheMunnarQueen,
            MayfairDarjeeling, ShervaniNainital, CoorgWildernessResort,
            JWMarriottMussoorie, KodaiResorts, TheKhyberGulmarg
        };
//String[] resorts = {
  //          "ClubMahindraManali", "TheOberoiShimla", "SterlingOoty", "TheMunnarQueen",
   //         "MayfairDarjeeling", "ShervaniNainital", "CoorgWildernessResort",
     //       "JWMarriottMussoorie", "KodaiResorts", "TheKhyberGulmarg"
      //  };



        System.out.println("Total number of hill station resorts: " + resorts.length);
        for (String resort : resorts) {
            System.out.println(resort);
        }
    }
}
