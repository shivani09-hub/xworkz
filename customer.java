class customer{


public static void buy(String vegetables,int quantity,String place)
{
System.out.println("customer buy the vegetable" + vegetables);
shop.sell(vegetables,quantity);
System.out.println("customer ended with buyong" + vegetables);
}
}