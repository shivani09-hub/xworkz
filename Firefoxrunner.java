class Firefoxrunner{

public static void main(String args[])
{
Boolean userisregister=Firefox.registeruser("shivani","b","manglore","shivani","shivani");
System.out.println("the user is register" +userisregister);
if(userisregister)Firefox.getuserinfo();
}



}