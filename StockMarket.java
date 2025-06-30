public class StockMarket {
    public static void main(String[] args) {
        String[] stocks = {
            "Reliance Industries",
            "Tata Consultancy Services (TCS)",
            "Infosys",
            "HDFC Bank",
            "ICICI Bank",
            "Larsen & Toubro (L&T)",
            "State Bank of India (SBI)",
            "Hindustan Unilever (HUL)",
            "Bharti Airtel",
            "Wipro"
        };

        System.out.println("Total number of popular stocks: " + stocks.length);
        System.out.println("\nList of Stock Market Companies:");

        for (String stock : stocks) {
            System.out.println(stock);
        }
    }
}
