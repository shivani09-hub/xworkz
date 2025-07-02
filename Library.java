public class Library {

        static String ToKillAMockingbird = "To Kill a Mockingbird";
    static String NineteenEightyFour = "1984";
    static String PrideAndPrejudice = "Pride and Prejudice";
    static String TheGreatGatsby = "The Great Gatsby";
    static String MobyDick = "Moby Dick";
    static String WarAndPeace = "War and Peace";
    static String TheHobbit = "The Hobbit";
    static String JaneEyre = "Jane Eyre";
    static String CrimeAndPunishment = "Crime and Punishment";
    static String TheAlchemist = "The Alchemist";

    public static void main(String[] args) {
        String[] books = {
            ToKillAMockingbird, NineteenEightyFour, PrideAndPrejudice,
            TheGreatGatsby, MobyDick, WarAndPeace, TheHobbit,
            JaneEyre, CrimeAndPunishment, TheAlchemist
        };
 //String[] books = {
   //         "ToKillAMockingbird", "NineteenEightyFour", "PrideAndPrejudice",
     //       "TheGreatGatsby", "MobyDick", "WarAndPeace", "TheHobbit",
       //     "JaneEyre", "CrimeAndPunishment", "TheAlchemist"
        //};



        System.out.println("Total number of books in library: " + books.length);
        for (String book : books) {
            System.out.println(book);
        }
    }
}
