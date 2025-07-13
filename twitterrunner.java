class twitterrunner{
public static void main(String[] args){
Boolean userisregistered=twitter.userregister("shivani","b","shivani@gmail.com","manglore","female");
System.out.println("user is register" + userisregistered);

if(userisregistered)twitter.getuserinfo();
}
}