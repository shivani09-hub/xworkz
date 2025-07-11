class twitterrunner{
public static void main(String[] args){
Boolean userisregistered=twitter.userregister("shivani","b");
System.out.println("user is register" + userisregistered);

twitter.getuserinfo();
}
}