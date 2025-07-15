public class DominosMenu
{
    public static int getFoodPrice(String foodName)
    {
        int price = 0;

        if (foodName == "Margherita")                  
        { price = 99; }
        else if (foodName == "Double Cheese Margherita")
        { price = 185; }
        else if (foodName == "Cheese & Corn")
        { price = 165; }
        else if (foodName == "Cheese & Tomato")
        { price = 165; }
        else if (foodName == "Fresh Veggie")
        { price = 185; }
        else if (foodName == "Farmhouse")
        { price = 215; }
        else if (foodName == "Peppy Paneer")
        { price = 215; }
        else if (foodName == "Mexican Green Wave")
        { price = 215; }
        else if (foodName == "Veggie Paradise")
        { price = 215; }
        else if (foodName == "Veg Extravaganza")
        { price = 235; }
        else if (foodName == "Paneer Makhani")
        { price = 215; }
        else if (foodName == "Indi Tandoori Paneer")
        { price = 235; }
        else if (foodName == "Achari Do Pyaza")
        { price = 165; }
        else if (foodName == "Deluxe Veggie")
        { price = 235; }
        else if (foodName == "5 Pepper")
        { price = 235; }
        else if (foodName == "Kadhai Paneer")
        { price = 215; }
        else if (foodName == "Pizza Mania Golden Corn")
        { price = 79; }
        else if (foodName == "Pizza Mania Veg Loaded")
        { price = 135; }
        else if (foodName == "Pizza Mania Cheesy")
        { price = 99; }
        else if (foodName == "Pizza Mania Paneer Special")
        { price = 95; }
        else if (foodName == "Veg Pasta")
        { price = 169; }
        else if (foodName == "Garlic Breadsticks")
        { price = 99; }
        else if (foodName == "Stuffed Garlic Bread")
        { price = 145; }
        else if (foodName == "Potato Cheese Shots")
        { price = 59; }
        else if (foodName == "Corn 'N' Cheese Shots")
        { price = 65; }
        else if (foodName == "Crunchy Strips")
        { price = 59; }
        else if (foodName == "Cheesy Jalapeno Dip")
        { price = 25; }
        else if (foodName == "Cheesy Dip")
        { price = 25; }
        else if (foodName == "Herb & Cheese Dip")
        { price = 49; }
        else if (foodName == "Mixed Veg Salad")
        { price = 109; }
        else if (foodName == "Burger Pizza Classic Veg")
        { price = 105; }
        else
        { System.out.println(foodName + " is Invalid"); }

        return price;
    }

   
}
