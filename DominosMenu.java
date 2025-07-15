public class DominosMenu
{
    public static int getFoodPrice(String foodName)
    {
        int price = 0;

        if (foodName == "Margherita")                  
        { price = 99; 
return price;}
        else if (foodName == "Double Cheese Margherita")
        { price = 185; 
return price;}

        else if (foodName == "Cheese & Corn")
        { price = 165; 
return price;}

        else if (foodName == "Cheese & Tomato")
        { price = 165; 
return price;
}
        else if (foodName == "Fresh Veggie")
        { price = 185; 
return price;
}
        else if (foodName == "Farmhouse")
        { price = 215;
return price;

 }
        else if (foodName == "Peppy Paneer")
        { price = 215;
return price;
 }
        else if (foodName == "Mexican Green Wave")
        { price = 215;
return price;
 }
        else if (foodName == "Veggie Paradise")
        { price = 215;
return price;
 }
        else if (foodName == "Veg Extravaganza")
        { price = 235; 
return price;
}
        else if (foodName == "Paneer Makhani")
        { price = 215;
return price;
 }
        else if (foodName == "Indi Tandoori Paneer")
        { price = 235;
return price;
 }
        else if (foodName == "Achari Do Pyaza")
        { price = 165;
return price;
 }
        else if (foodName == "Deluxe Veggie")
        { price = 235;
return price;
 }
        else if (foodName == "5 Pepper")
        { price = 235;
return price;
 }
        else if (foodName == "Kadhai Paneer")
        { price = 215; 
return price;

}
        else if (foodName == "Pizza Mania Golden Corn")
        { price = 79;

	return price;
 }
        else if (foodName == "Pizza Mania Veg Loaded")
        { price = 135;
	return price;
 }
        else if (foodName == "Pizza Mania Cheesy")
        { price = 99;
	return price;
 }
        else if (foodName == "Pizza Mania Paneer Special")
        { price = 95;
	return price;
 }
        else if (foodName == "Veg Pasta")
        { price = 169; 
	return price;
}
        else if (foodName == "Garlic Breadsticks")
        { price = 99;
	return price;
 }
        else if (foodName == "Stuffed Garlic Bread")
        { price = 145;
	return price;
 }
        else if (foodName == "Potato Cheese Shots")
        { price = 59;
	return price;
 }
        else if (foodName == "Corn 'N' Cheese Shots")
        { price = 65;
return price;
 }
        else if (foodName == "Crunchy Strips")
        { price = 59;
	return price;
 }
        else if (foodName == "Cheesy Jalapeno Dip")
        { price = 25;
		return price;
 }
        else if (foodName == "Cheesy Dip")
        { price = 25;
		return price;
 }
        else if (foodName == "Herb & Cheese Dip")
        { price = 49;
return price;
 }
        else if (foodName == "Mixed Veg Salad")
        { price = 109;
return price;
 }
        else if (foodName == "Burger Pizza Classic Veg")
        { price = 105; 
return price;
}
        else
        { System.out.println(foodName + " is Invalid"); }

        return price;
    }
 public static int getFoodPrice(String foodName, int quantity)
    {
        int price = 0;

        if (foodName == "Margherita")                  
        { price = 99*quantity;
 return price;
 }
        else if (foodName == "Double Cheese Margherita")
        { price = 185; 
 return price;
}
        else if (foodName == "Cheese & Corn")
        { price = 165;
 return price;
 }
        else if (foodName == "Cheese & Tomato")
        { price = 165;
 return price;
 }
        else if (foodName == "Fresh Veggie")
        { price = 185; 
 return price;
}
        else if (foodName == "Farmhouse")
        { price = 215;
 return price;
 }
        else if (foodName == "Peppy Paneer")
        { price = 215;
 return price;
 }
        else if (foodName == "Mexican Green Wave")
        { price = 215;
 return price;
 }
        else if (foodName == "Veggie Paradise")
        { price = 215;
 return price;
 }
        else if (foodName == "Veg Extravaganza")
        { price = 235;
 return price;
 }
        else if (foodName == "Paneer Makhani")
        { price = 215;
 return price;
 }
        else if (foodName == "Indi Tandoori Paneer")
        { price = 235;
 return price;
 }
        else if (foodName == "Achari Do Pyaza")
        { price = 165; 
 return price;
}
        else if (foodName == "Deluxe Veggie")
        { price = 235;
 return price;
 }
        else if (foodName == "5 Pepper")
        { price = 235;
 return price;
 }
        else if (foodName == "Kadhai Paneer")
        { price = 215;
 return price;
 }
        else if (foodName == "Pizza Mania Golden Corn")
        { price = 79;
 return price;
 }
        else if (foodName == "Pizza Mania Veg Loaded")
        { price = 135;
 return price;
 }
        else if (foodName == "Pizza Mania Cheesy")
        { price = 99; 
 return price;
}
        else if (foodName == "Pizza Mania Paneer Special")
        { price = 95;
 return price;
 }
        else if (foodName == "Veg Pasta")
        { price = 169; 
 return price;
}
        else if (foodName == "Garlic Breadsticks")
        { price = 99;
 return price;
 }
        else if (foodName == "Stuffed Garlic Bread")
        { price = 145;
 return price;
 }
        else if (foodName == "Potato Cheese Shots")
        { price = 59;
 return price;
 }
        else if (foodName == "Corn 'N' Cheese Shots")
        { price = 65;
 return price;
 }
        else if (foodName == "Crunchy Strips")
        { price = 59; 
 return price;
}
        else if (foodName == "Cheesy Jalapeno Dip")
        { price = 25;
 return price;
 }
        else if (foodName == "Cheesy Dip")
        { price = 25; 
 return price;
}
        else if (foodName == "Herb & Cheese Dip")
        { price = 49; 
 return price;

}
        else if (foodName == "Mixed Veg Salad")
        { price = 109; 
 return price;
}
        else if (foodName == "Burger Pizza Classic Veg")
        { price = 105; 
 return price;
}
        else
        { System.out.println(foodName + " is Invalid"); }

        return price;

}
}
