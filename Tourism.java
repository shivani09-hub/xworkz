public class Tourism {
       static String Manali = "Manali";
    static String Shimla = "Shimla";
    static String Ooty = "Ooty";
    static String Munnar = "Munnar";
    static String Darjeeling = "Darjeeling";
    static String Nainital = "Nainital";
    static String Coorg = "Coorg";
    static String Mussoorie = "Mussoorie";
    static String Kodaikanal = "Kodaikanal";
    static String Gulmarg = "Gulmarg";

      static String Goa = "Goa";
    static String MarinaBeach = "Marina Beach";
    static String Varkala = "Varkala";
    static String Kovalam = "Kovalam";
    static String BagaBeach = "Baga Beach";
    static String PuriBeach = "Puri Beach";
    static String Gokarna = "Gokarna";
    static String Alibaug = "Alibaug";
    static String Radhanagar = "Radhanagar";
    static String Digha = "Digha";

    static String Hampi = "Hampi";
    static String RedFort = "Red Fort";
    static String QutubMinar = "Qutub Minar";
    static String AjantaCaves = "Ajanta Caves";
    static String Charminar = "Charminar";
    static String FatehpurSikri = "Fatehpur Sikri";
    static String KonarkSunTemple = "Konark Sun Temple";
    static String SanchiStupa = "Sanchi Stupa";
    static String GatewayOfIndia = "Gateway of India";
    static String JallianwalaBagh = "Jallianwala Bagh";

    
    static String JimCorbett = "Jim Corbett";
    static String Kaziranga = "Kaziranga";
    static String Sundarbans = "Sundarbans";
    static String GirForest = "Gir Forest";
    static String Bandipur = "Bandipur";
    static String Periyar = "Periyar";
    static String Ranthambore = "Ranthambore";
    static String Kanha = "Kanha";
    static String Nagarhole = "Nagarhole";
    static String Sariska = "Sariska";

    public static void main(String[] args) {
               String[] hillStations = { Manali, Shimla, Ooty, Munnar, Darjeeling,
                                  Nainital, Coorg, Mussoorie, Kodaikanal, Gulmarg };
        String[] beaches = { Goa, MarinaBeach, Varkala, Kovalam, BagaBeach,
                             PuriBeach, Gokarna, Alibaug, Radhanagar, Digha };
        String[] historicalPlaces = { Hampi, RedFort, QutubMinar, AjantaCaves, Charminar,
                                      FatehpurSikri, KonarkSunTemple, SanchiStupa, GatewayOfIndia, JallianwalaBagh };
        String[] wildlife = { JimCorbett, Kaziranga, Sundarbans, GirForest, Bandipur,
                              Periyar, Ranthambore, Kanha, Nagarhole, Sariska };

              System.out.println("1. Hill Stations (" + hillStations.length + " places):");
        for (String place : hillStations) System.out.println("- " + place);

        System.out.println("2. Beaches (" + beaches.length + " places):");
        for (String place : beaches) System.out.println("- " + place);

        System.out.println("3. Historical Places (" + historicalPlaces.length + " places):");
        for (String place : historicalPlaces) System.out.println("- " + place);

        System.out.println("4. Wildlife Sanctuaries (" + wildlife.length + " places):");
        for (String place : wildlife) System.out.println("- " + place);

            }
}
