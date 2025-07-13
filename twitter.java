class twitter{
static String firstname;
static String lastname;
static String emailid;
static String place;
static String gender;
public static boolean userregister(String fname,String lname,String email,String plc,String gen){

Boolean isregistereduser=false;
Boolean firstnamevalid=false;
Boolean lastnamevalid=false;
Boolean emailidvalid=false;
boolean placevalid=false;
boolean gendervalid=false;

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
else{
System.out.println("lastname is not valid");
}
if(email!=null){
emailid=email;
emailidvalid=true;
}
else
{
System.out.println("email is not valid");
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
if(gen!=null)
{
gender=gen;
gendervalid=true;
}
else
{
System.out.println("gender is  not valid");
}
if(firstnamevalid && lastnamevalid && emailidvalid && placevalid && gendervalid){
isregistereduser=true;
}
return isregistereduser;
}
public static void getuserinfo(){
System.out.println("the first name is " +firstname);
System.out.println("the last name is " +lastname);
System.out.println("the emailid is " +emailid);
System.out.println("the pace is" +place);
System.out.println("the gender is" +gender);
}
}
