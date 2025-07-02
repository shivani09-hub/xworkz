public class StockMarket {

    public static void main(String[] args) {
string static RelianceIndustrie="RELIANCEINDUSTRIES";
string static TataConsultancyServices(TCS)="Tata Consultancy Services (TCS)";
string static Infosys="INFOSYS";
string static HDFCBank="HDFCBANK";
string static ICICIBank="ICICIBANK";
string static Larsen&Toubro(L&T)="LARSEN&TURBO";
string static StateBankofIndia(SBI)="STATEOF INDIA";


        String[] stocks = {RelianceIndustries,TataConsultancyServices(TCS),Infosys,HDFCBank,ICICIBank,Larsen&Toubro(L&T),StateBankofIndia(SBI),
                    };

            //"Reliance Industries",
           // "Tata Consultancy Services (TCS)",
           // "Infosys",
            //"HDFC Bank",
           // "ICICI Bank",
           // "Larsen & Toubro (L&T)",
            //"State Bank of India (SBI)",
                    //};

        System.out.println("Total number of popular stocks: " + stocks.length);
        System.out.println("\nList of Stock Market Companies:");

        for (String stock : stocks) {
            System.out.println(stock);
        }
    }
}
