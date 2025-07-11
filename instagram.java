class instagram{
static String firstname;
static String lastname;
public static boolean userregister(String fname,String lname){

Boolean isregistereduser=false;
Boolean firstnamevalid=false;
Boolean lastnamevalid=false;
if(fname!=null){
firstname=fname;
firstnamevalid=true;
}
if(lname!=null)
{
lastname=lname;
lastnamevalid=true;
}
if(firstnamevalid==true && lastnamevalid==true){
isregistereduser=true;
}
return isregistereduser;
}
public static void getuserinfo(){
System.out.println("the first name is" +firstname);
System.out.println("the last name is" +lastname);
}
}

