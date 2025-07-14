class Market{

static String vegetables;
static String clothes;
static String grossary;
static int no_of_vegetables;
static int no_of_items;
public static String getVegetables(){
vegetables="tomato";
return vegetables;
}
public static String getClothes(){
clothes="sarry";
return clothes;
}
public static String getGrossary(){
grossary="sweats";
return grossary;
}
public static int getno_of_vegetables(){
no_of_vegetables=10;
return no_of_vegetables;
}
public static int getno_of_items(){
no_of_items=15;
return no_of_items;
}
public static void getuserinfo(){
System.out.println("the vegetables is" +vegetables);
System.out.println("the clothe is" +clothes);
System.out.println("the grossary is" +grossary);
System.out.println("no of vegetables is" +no_of_vegetables);
System.out.println("no of items is" +no_of_items);
}




}