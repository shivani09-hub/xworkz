class ZeptoRunner{

public static void main(String args[])
{
Boolean userisregister=Zepto.registeruser("shivani","b","manglore","shivani","shivani");
System.out.println("the user is register" +userisregister);
if(userisregister)Zepto.getuserinfo();
}



}