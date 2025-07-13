class instagramrunner{
public static void main(String[] args){
Boolean userisregistered=instagram.userregister("shivani","b","manglore","shivani","shivani");
System.out.println("user is register" + userisregistered);

if(userisregistered)instagram.getuserinfo();
}
}