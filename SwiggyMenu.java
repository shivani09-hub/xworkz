public class SwiggyMenu
{
    public static int getFoodPrice(String foodName)
    {
        int price = 0;

        if (foodName == "Masala Dosa")
        {
            price = 110;
return price;
        }
        else if (foodName == "Paneer Biryani")
        {
            price = 180;
return price;

        }
        else if (foodName == "Paneer Butter Masala")
        {
            price = 160;
return price;

        }
        else if (foodName == "Dal Khichdi")
        {
            price = 150;
return price;

        }
        else if (foodName == "Margherita Pizza")
        {
            price = 220;
return price;

        }
        else if (foodName == "Pav Bhaji")
        {
            price = 130;
return price;

        }
        else if (foodName == "Vada")
        {
            price = 30;
return price;

        }
        else if (foodName == "Idli")
        {
            price = 60;
return price;

        }
        else if (foodName == "Pongal")
        {
            price = 120;
return price;

        }
        else if (foodName == "Samosa")
        {
            price = 35;
return price;

        }
        else if (foodName == "Green Salad")
        {
            price = 90;
return price;

        }
        else if (foodName == "Chana Masala")
        {
            price = 140;
return price;

        }
        else if (foodName == "Rajma Chawal")
        {
            price = 150;
return price;

        }
        else if (foodName == "Palak Paneer")
        {
            price = 160;
return price;

        }
        else if (foodName == "Matar Paneer")
        {
            price = 150;
return price;

        }
        else if (foodName == "Paneer Tikka")
        {
            price = 170;
return price;

        }
        else if (foodName == "Aloo Gobi")
        {
            price = 130;
        }
        else if (foodName == "Jeera Aloo")
        {
            price = 120;
return price;

        }
        else if (foodName == "Batata Vada")
        {
            price = 40;
return price;

        }
        else if (foodName == "Mixed Veg Curry")
        {
            price = 140;
return price;

        }
        else if (foodName == "Dal Makhani")
        {
            price = 160;
return price;

        }
        else if (foodName == "Veg Fried Rice")
        {
            price = 130;
return price;

        }
        else if (foodName == "Veg Biryani")
        {
            price = 170;
return price;

        }
        else if (foodName == "Veg Burger")
        {
            price = 120;
return price;

        }
        else if (foodName == "Veg Pizza")
        {
            price = 200;
return price;

        }
        else if (foodName == "Garlic Bread")
        {
            price = 100;
return price;

        }
        else if (foodName == "Cheese Ball")
        {
            price = 150;
return price;

        }
        else if (foodName == "Corn Chaat")
        {
            price = 80;
return price;

        }
        else if (foodName == "Jalebi")
        {
            price = 50;
return price;

        }
        else if (foodName == "Rasgulla")
        {
            price = 60;
return price;

        }
        else
        {
            System.out.println(foodName + " is Invalid");
        }

        return price;
    }
 
public static int getFoodPrice(String foodName,int quantity){
int price = 0;

        if (foodName == "Masala Dosa")
        {
            price = 110*quantity;
return price;
        }
        else if (foodName == "Paneer Biryani")
        {
            price = 180;
return price;

        }
        else if (foodName == "Paneer Butter Masala")
        {
            price = 160;
return price;

        }
        else if (foodName == "Dal Khichdi")
        {
            price = 150;
return price;

        }
        else if (foodName == "Margherita Pizza")
        {
            price = 220;
return price;

        }
        else if (foodName == "Pav Bhaji")
        {
            price = 130;
return price;

        }
        else if (foodName == "Vada")
        {
            price = 30;
return price;

        }
        else if (foodName == "Idli")
        {
            price = 60;
return price;

        }
        else if (foodName == "Pongal")
        {
            price = 120;
return price;

        }
        else if (foodName == "Samosa")
        {
            price = 35;
return price;

        }
        else if (foodName == "Green Salad")
        {
            price = 90;
return price;

        }
        else if (foodName == "Chana Masala")
        {
            price = 140;
return price;

        }
        else if (foodName == "Rajma Chawal")
        {
            price = 150;
return price;

        }
        else if (foodName == "Palak Paneer")
        {
            price = 160;
return price;

        }
        else if (foodName == "Matar Paneer")
        {
            price = 150;
return price;

        }
        else if (foodName == "Paneer Tikka")
        {
            price = 170;
return price;

        }
        else if (foodName == "Aloo Gobi")
        {
            price = 130;
return price;

        }
        else if (foodName == "Jeera Aloo")
        {
            price = 120;
return price;

        }
        else if (foodName == "Batata Vada")
        {
            price = 40;
return price;

        }
        else if (foodName == "Mixed Veg Curry")
        {
            price = 140;
return price;

        }
        else if (foodName == "Dal Makhani")
        {
            price = 160;
return price;

        }
        else if (foodName == "Veg Fried Rice")
        {
            price = 130;
return price;

        }
        else if (foodName == "Veg Biryani")
        {
            price = 170;
return price;

        }
        else if (foodName == "Veg Burger")
        {
            price = 120;
return price;

        }
        else if (foodName == "Veg Pizza")
        {
            price = 200;
return price;

        }
        else if (foodName == "Garlic Bread")
        {
            price = 100;
return price;

        }
        else if (foodName == "Cheese Ball")
        {
            price = 150;
return price;

        }
        else if (foodName == "Corn Chaat")
        {
            price = 80;
return price;

        }
        else if (foodName == "Jalebi")
        {
            price = 50;
return price;

        }
        else if (foodName == "Rasgulla")
        {
            price = 60;
return price;

        }
        else
        {
            System.out.println(foodName + " is Invalid");
        }

        return price;
}
}
 