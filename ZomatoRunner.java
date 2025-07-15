class ZomatoRunner {
    public static void main(String[] args) {
        String foodName = "Chicken Biryani";
     

        int price = ZomatoMenu.getFoodPrice(foodName);
        System.out.println("The price  for " + foodName + " is: " + price);
int quantity=3;
 double pricewithquantity= ZomatoMenu.getFoodPrice(foodName,quantity);
        System.out.println("The price  for  " + foodName + "with quantity"+quantity+ " is: " + pricewithquantity);

    }
}