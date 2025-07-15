class SwiggyRunner {
    public static void main(String[] args) {
        String foodName = "Masala Dosa";
     

        double price = SwiggyMenu.getFoodPrice(foodName);
 System.out.println("The price  for 1 " + foodName + " is: " + price);
int quantity=3;
 double pricewithquantity= SwiggyMenu.getFoodPrice(foodName,quantity);
        System.out.println("The price  for  " + foodName + "with quantity"+quantity+ " is: " + pricewithquantity);
    }
}