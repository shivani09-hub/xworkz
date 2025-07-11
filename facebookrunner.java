class facebookrunner{
public static void main(String[] args){
Boolean userisregistered=facebook.registeruser("shivani","b");
System.out.println("is user registered" +userisregistered);
facebook.getuserinfo();
}

}