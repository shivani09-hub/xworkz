class facebook{

static String firstname;
static String lastname;
static String dob;
static String place;
static String password;
static String confirmpassword;
static String dateofbirth;
public static Boolean registeruser(String fname,String lname,String dob,String plc,String pwd,String cpwd ){
boolean isuserregistered=false;
boolean firstnamevalid=false;
boolean lastnamevalid=false;
boolean dateofbirthvalid=false;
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
if(dob!=null){
	dateofbirth=dob;
	dateofbirthvalid=true;
}
else
{
System.out.println("date of birth is not valid");
}
if(plc!=null){
	place=plc;
	placevalid=true;
}
else
{
System.out.println("place is not valid");
}

if(pwd!=null){
	password=pwd;
	passwordvalid=true;
}
else
{
System.out.println("password is not valid");
}
if(cpwd!=null){
	confirmpassword=cpwd;
	confirmpasswordvalid=true;
}
else
{
System.out.println("confirm password is not valid");
}

if(firstnamevalid && lastnamevalid && dateofbirthvalid && placevalid && passwordvalid && confirmpasswordvalid==true){
isuserregistered=true;
}
else
{
System.out.println("user is not exist");
}
return isuserregistered;
}
public static void getuserinfo(){
System.out.println("the first name is " + firstname);
System.out.println("the lastname is " + lastname);
System.out.println("the date of births is" +dateofbirth);
System.out.println("person place is" +place);
System.out.println("password is" +password);
System.out.println("confirmation password is" +confirmpassword);

}


}