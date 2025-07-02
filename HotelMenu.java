public class HotelMenu {
static String Idli="IDLI";
static String Dosa="dosa";
static String Upma="upma";
static String PuriBhaji="PURIBHAJI";
static String Paratha="PARATHA";
static String CholeBhature="CHOLEBHATURE";
static String PavBhaji="PAVBHAJI";
static String VegBiryani="VEGBIRIYANI";
static String PaneerButterMasala="BUTTERMASALA";
static String MasalaDosa="MASALADOSA";
static String Uttapam="UTTAPAM";
static String NonVegThali="NONVEGTHALI";
static String Samosa="SAMOSA";
static String Pakora="PAKORA";


    public static void main(String[] args) {
        String[] menuItems = {Idli,Dosa,Upma,PuriBhaji,Paratha,CholeBhature,PavBhaji,VegBiryani,PaneerButterMasala,MasalaDosa,Uttapam,NonVegThali,Samosa,Pakora};

            //"Idli", "Dosa", "Vada", "Upma", "Poha",
           // "Puri Bhaji", "Paratha", "Chole Bhature", "Pav Bhaji", "Veg Biryani",
            //"Chicken Biryani", "Paneer Butter Masala", "Butter Naan", "Masala Dosa", "Uttapam",
                       //"Non-Veg Thali", "Samosa", "Pakora", "Kofta Curry", "Kheer"
        //};

        System.out.println("Total number of hotel menu items: " + menuItems.length);

        for (String item : menuItems) {
            System.out.println(item);
        }
    }
}
