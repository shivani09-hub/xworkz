class DominosRunner {
    public static void main(String[] args) {
        String foodName = "Margherita";
     

        int price = DominosMenu.getFoodPrice(foodName);
        System.out.println("The price  for " + foodName + " is: " + price);
int quantity=3;
 double pricewithquantity= DominosMenu.getFoodPrice(foodName,quantity);
        System.out.println("The price  for  " + foodName + "with quantity"+quantity+ " is: " + pricewithquantity);

    }
}