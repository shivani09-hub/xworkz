public class HospitalDoctors {
static String DrAartiSharma="ARATHISHARMA";
static String DrRameshPatel="rameshpatel";
static String DrSnehaIyer="SNEHAIYER";
static String DrAnilMehra="ANILMEHRA";
static String DrPriyaDesai="PRIYADESAI";
static String DrVishalGupta="VISHALGUPTA";
static String DrKavitaMenon="KAVITAMENON";
static String DrRajeevKhanna="RAJEEVKHANNA";
static String DrMeenakshiRao="MEENAKSHIRAO";


    public static void main(String[] args) {
        String[] doctors = {DrAartiSharma,DrRameshPatel,DrSnehaIyer,DrAnilMehra,DrPriyaDesai,DrVishalGupta,DrKavitaMenon,DrRajeevKhanna,DrMeenakshiRao};
            //"Dr.AartiSharma", 
            //"Dr.RameshPatel", 
            //"Dr.SnehaIyer", 
            //"Dr.AnilMehra", 
            //"Dr.PriyaDesai",
            //"Dr.VishalGupta", 
            //"Dr.KavitaMenon", 
            //"Dr.RajeevKhanna", 
            //"Dr.MeenakshiRao", 
                   //};

        System.out.println("Total number of doctors in hospital: " + doctors.length);
        System.out.println("\nList of Doctors:");

        for (String doctor : doctors) {
            System.out.println(doctor);
        }
    }
}
