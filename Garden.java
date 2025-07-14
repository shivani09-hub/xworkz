class Garden {
    static String communication;
    static int cost;
    static String safety;
    static String color;

    public static String getCommunication() {
        communication = "free environment";
        return communication;
    }

    public static int getCost() {
                cost = 2000;
        return cost;
    }

    public static String getSafety() {
       safety = "medium saftey";
        return safety;
    }

    public static String getColor() {
 
        color = "green";
        return color;
    }

    public static void getInfo() {
        System.out.println("Communication method: " + communication);
        System.out.println("Estimated startup cost (USD): " + cost);
        System.out.println("Safety level: " + safety);
        System.out.println("Color scheme: " + color);
    }
}
