class apnarunner{

public static void main(String args[])
{
boolean userisregister=apna.registeruser("shivani","b","shivani@123","00/01/2003","shivani","shivani");
System.out.println("the user is register is" +userisregister);
if(userisregister)apna.getuserinfo();
}




}