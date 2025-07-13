class facebookrunner{
public static void main(String[] args){
Boolean userisregistered=facebook.registeruser("shivani","b","09/01/2003","manglore","shivu","shivu");
System.out.println("is user registered" +userisregistered);
if(userisregistered)facebook.getuserinfo();
}

}