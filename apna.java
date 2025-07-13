class apna{

static String firstname;
static String lastname;
static String emailid;

static String dateofbirth;
static String password;
static String confirmpassword;
public static Boolean registeruser(String fname, String lname,String email,String dob,String pwd,String cpwd)
{
boolean isuserregister=false;
boolean firstnamevalid=false;
boolean lastnamevalid=false;
boolean emailidvalid=false;

boolean dateofbirthvalid=false;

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
if(email!=null)
{
	emailid=email;
	emailidvalid=true;
}
else
{
	System.out.println("emailed is not valid");
}
if(dob!=null){
	dateofbirth=dob;
	dateofbirthvalid=true;
}
else
{
System.out.println("date of birth is not valid");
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
else{

System.out.println("confirm password is not valid");
}
if(firstnamevalid && lastnamevalid  && emailidvalid  && dateofbirthvalid && passwordvalid && confirmpasswordvalid && password==confirmpassword)
{
isuserregister=true;
}
else {
System.out.println("user is not exist");
}
return isuserregister;
}
public static void getuserinfo(){
System.out.println("the firstname is" + firstname);
System.out.println("the lastname is" + lastname);
System.out.println("the emailed is" + emailid);
System.out.println("the date of birth is" + dateofbirth);
System.out.println("the password is" + password);
System.out.println("the confirm password is" + confirmpassword);
}

}