class instagram{
static String firstname;
static String lastname;
static String place;
static String password;
static String confirmpassword;
public static boolean userregister(String fname,String lname,String plc,String pwd,String cpwd){

Boolean isregistereduser=false;
Boolean firstnamevalid=false;
Boolean lastnamevalid=false;
boolean placevalid=false;
boolean passwordvalid=false;
boolean confirmpasswordvalid=false;
if(fname!=null){
firstname=fname;
firstnamevalid=true;
}
else
{
System.out.println("firstname is not valid");
}
if(lname!=null)
{
lastname=lname;
lastnamevalid=true;
}
else
{
System.out.println("lastname is not valid");
}
if(plc!=null)
{
place=plc;
placevalid=true;
}
else
{
System.out.println("place is not valid");
}
if(pwd!=null)
{
password=pwd;
passwordvalid=true;
}
else
{
System.out.println("password is not valid");
}
if(cpwd!=null)
{
confirmpassword=cpwd;
confirmpasswordvalid=true;
}
else
{
System.out.println("confirm password is not valid");
} 

if(firstnamevalid && lastnamevalid && placevalid && passwordvalid && confirmpasswordvalid && password==confirmpassword){
isregistereduser=true;
}
return isregistereduser;
}
public static void getuserinfo(){
System.out.println("the first name is" +firstname);
System.out.println("the last name is" +lastname);
System.out.println("the place is "+place);
System.out.println("the password is" +password);
System.out.println("the confirm password is" +confirmpassword);
}
}

