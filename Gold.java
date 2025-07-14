class Gold{
static String goldType;
static String goldGram;
static String mixture_of_copper;
static int rate;
static String topPlace;
public static String getgoldType(){
goldType="24 carrot";
return goldType;
}
public static String getgoldGram(){
goldGram="10grm";
return goldGram;
}
public static String getMixture_of_copper(){
mixture_of_copper="25%";
return mixture_of_copper;
}
public static int getRate(){
rate=10000;
return rate;
}
public static String  getTopPlace(){
topPlace="kolar";
return topPlace;
}
public static void getuserinfo(){
System.out.println("the gold type is" +goldType);
System.out.println("the gold gram is" +goldGram);
System.out.println("the gold with mixture of copper is" +mixture_of_copper);
System.out.println("the rate of gold is" +rate);
System.out.println("the top 1 plqace for importing gold is" +topPlace);
}






}