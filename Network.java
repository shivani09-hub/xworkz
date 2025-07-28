public class Network {
    int networkId;
    String name;
    String type;
    double bandwidthMbps;
    boolean isSecure;
    String provider;

    public Network(int networkId, String name, String type, double bandwidthMbps, boolean isSecure, String provider) {
        this.networkId = networkId;
        this.name = name;
        this.type = type;
        this.bandwidthMbps = bandwidthMbps;
        this.isSecure = isSecure;
        this.provider = provider;
    }

    public void displayInfo() {
        System.out.println("Network ID: " + networkId);
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Bandwidth: " + bandwidthMbps + " Mbps");
        System.out.println("Secure: " + isSecure);
        System.out.println("Provider: " + provider);
        System.out.println("-------------------------------------");
    }
}
