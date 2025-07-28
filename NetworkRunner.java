public class NetworkRunner {
    public static void main(String[] args) {
        Network n1 = new Network(1, "HomeNet", "WiFi", 100.5, true, "Airtel");
        Network n2 = new Network(2, "OfficeLAN", "LAN", 1000, true, "BSNL");
        Network n3 = new Network(3, "CafeZone", "WiFi", 50.2, false, "ACT");
        Network n4 = new Network(4, "MobileData", "4G", 150.8, true, "Jio");
        Network n5 = new Network(5, "CollegeNet", "LAN", 500.0, true, "Vodafone");
        Network n6 = new Network(6, "PublicWiFi", "WiFi", 20.0, false, "OpenNet");
        Network n7 = new Network(7, "GuestNet", "WiFi", 75.3, false, "Hathway");
        Network n8 = new Network(8, "VPN1", "VPN", 200.0, true, "NordVPN");
        Network n9 = new Network(9, "VPN2", "VPN", 300.0, true, "ExpressVPN");
        Network n10 = new Network(10, "Corporate", "LAN", 1200.0, true, "Reliance");
        Network n11 = new Network(11, "IoTNet", "5G", 250.0, true, "Jio");
        Network n12 = new Network(12, "GameZone", "LAN", 800.0, true, "ACT");
        Network n13 = new Network(13, "ServerNet", "Fiber", 2000.0, true, "Tata");
        Network n14 = new Network(14, "AirportFreeWiFi", "WiFi", 30.5, false, "OpenAir");
        Network n15 = new Network(15, "HotelWiFi", "WiFi", 45.0, false, "HotelLink");
        Network n16 = new Network(16, "MetroWiFi", "WiFi", 25.0, false, "CityNet");
        Network n17 = new Network(17, "ResearchLab", "LAN", 1500.0, true, "BSNL");
        Network n18 = new Network(18, "SchoolLAN", "LAN", 300.0, true, "Airtel");
        Network n19 = new Network(19, "FreelancerVPN", "VPN", 180.0, true, "SurfShark");
        Network n20 = new Network(20, "SmartHome", "WiFi", 120.0, true, "JioFiber");

        n1.displayInfo();
        n2.displayInfo();
        n3.displayInfo();
        n4.displayInfo();
        n5.displayInfo();
        n6.displayInfo();
        n7.displayInfo();
        n8.displayInfo();
        n9.displayInfo();
        n10.displayInfo();
        n11.displayInfo();
        n12.displayInfo();
        n13.displayInfo();
        n14.displayInfo();
        n15.displayInfo();
        n16.displayInfo();
        n17.displayInfo();
        n18.displayInfo();
        n19.displayInfo();
        n20.displayInfo();
    }
}
