public class McDonaldsVegMenu
{
    public static int getFoodPrice(String foodName)
    {
        int price = 0;
	 
        if (foodName == "Veg McMuffin")
        {
            price = 92;
		 return price;

        }
        else if (foodName == "Masala Wedges")
        {
            price = 44;
 return price;

        }
        else if (foodName == "Mexican McAloo Tikki Burger")
        {
            price = 85;
	 return price;

        }
        else if (foodName == "McVeggie Burger")
        {
            price = 120;
	 return price;

        }
        else if (foodName == "Veg Pizza McPuff")
        {
            price = 129;
		 return price;

        }
        else if (foodName == "McAloo Tikki Burger")
        {
            price = 86;
		 return price;

        }
        else if (foodName == "Small Cappuccino")
        {
            price = 142;
		 return price;

        }
        else if (foodName == "Iced Coffee")
        {
            price = 142;
		 return price;

        }
        else if (foodName == "Choco Hazelnut Shake")
        {
            price = 191;
		 return price;

        }
        else if (foodName == "Oreo Cookie & Cream Shake")
        {
            price = 191;
		 return price;

        }
        else if (foodName == "Chocolate Shake")
        {
            price = 141;
		 return price;

        }
        else if (foodName == "Strawberry Shake")
        {
            price = 141;
		 return price;

        }
        else if (foodName == "Hashbrown")
        {
            price = 61;
		 return price;

        }
        else if (foodName == "Cheesy Fries")
        {
            price = 119;
	 return price;

        }
        else if (foodName == "Veg Rice Bowl")
        {
            price = 210;
		 return price;

        }
        else if (foodName == "Cheesy Rice Bowl")
        {
            price = 210;
		 return price;

        }
        else if (foodName == "Chocolate Chip Muffin")
        {
            price = 111;
		 return price;

        }
        else if (foodName == "Vanilla Chocolate Muffin")
        {
            price = 105;
		 return price;

        }
        else if (foodName == "McCafe Americano")
        {
            price = 133;
		 return price;

        }
        else if (foodName == "Raw Mango Fruit Splash")
        {
            price = 101;
		 return price;

        }
        else if (foodName == "Masala Scrambled Egg Wrap")
        {
            price = 227;
		 return price;

        }
        else if (foodName == "Classic Scrambled Egg Wrap")
        {
            price = 102;
		 return price;

        }
        else if (foodName == "Hot Cake")
        {
            price = 108;
		 return price;

        }
        else if (foodName == "Sausage McMuffin")         {
            price = 100;
		 return price;

        }
        else if (foodName == "Vegetable McMuffin Meal") 
        {
            price = 168;
		 return price;

        }
        else if (foodName == "McVeggie Meal")
        {
            price = 123;
		 return price;

        }
        else
        {
            System.out.println(foodName + " is Invalid");
        }

        return price;
    }

 public static int getFoodPrice(String foodName,int quantity)
    {
        int price = 0;

        if (foodName == "Veg McMuffin")
        {
            price = 92*quantity;
		 return price;

        }
        else if (foodName == "Masala Wedges")
        {
            price = 44;
		 return price*quantity;

        }
        else if (foodName == "Mexican McAloo Tikki Burger")
        {
            price = 85;
		 return price;

        }
        else if (foodName == "McVeggie Burger")
        {
            price = 120;
		 return price;

        }
        else if (foodName == "Veg Pizza McPuff")
        {
            price = 129;
		 return price;

        }
        else if (foodName == "McAloo Tikki Burger")
        {
            price = 86;
		 return price;

        }
        else if (foodName == "Small Cappuccino")
        {
            price = 142;
		 return price;

        }
        else if (foodName == "Iced Coffee")
        {
            price = 142;
		 return price;

        }
        else if (foodName == "Choco Hazelnut Shake")
        {
            price = 191;
		 return price;

        }
        else if (foodName == "Oreo Cookie & Cream Shake")
        {
            price = 191;
		 return price;

        }
        else if (foodName == "Chocolate Shake")
        {
            price = 141;
		 return price;

        }
        else if (foodName == "Strawberry Shake")
        {
            price = 141;
		 return price;

        }
        else if (foodName == "Hashbrown")
        {
            price = 61;
		 return price;

        }
        else if (foodName == "Cheesy Fries")
        {
            price = 119;
		 return price;

        }
        else if (foodName == "Veg Rice Bowl")
        {
            price = 210;
		 return price;

        }
        else if (foodName == "Cheesy Rice Bowl")
        {
            price = 210;
		 return price;

        }
        else if (foodName == "Chocolate Chip Muffin")
        {
            price = 111;
		 return price;

        }
        else if (foodName == "Vanilla Chocolate Muffin")
        {
            price = 105;
		 return price;

        }
        else if (foodName == "McCafe Americano")
        {
            price = 133;
		 return price;

        }
        else if (foodName == "Raw Mango Fruit Splash")
        {
            price = 101;

		 return price;

        }
        else if (foodName == "Masala Scrambled Egg Wrap")
        {
            price = 227;
		 return price;

        }
        else if (foodName == "Classic Scrambled Egg Wrap")
        {
            price = 102;
		 return price;

        }
        else if (foodName == "Hot Cake")
        {
            price = 108;
		 return price;

        }
        else if (foodName == "Sausage McMuffin") // treat as veg substitute example
        {
            price = 100;
		 return price;

        }
        else if (foodName == "Vegetable McMuffin Meal") 
        {
            price = 168;
		 return price;

        }
        else if (foodName == "McVeggie Meal")
        {
            price = 123;
		 return price;

        }
               else
        {
            System.out.println(foodName + " is Invalid");
        }

        return price;
  }
   
}
