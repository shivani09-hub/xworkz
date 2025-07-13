class swayamrunner{

public static void main(String args[]){
boolean userisregister=Swayam.registeruser("shivani","b","manglore","shiva","shiva");
System.out.println("is user register" +userisregister);
if(userisregister)Swayam.getuserinfo();
}

}