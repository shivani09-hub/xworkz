
class passsportseva{
static String firstname;
static String surname;
static String password;
static String confirmpassword;
public static Boolean registeredUser(String fname,String sname,String pwd,String cpwd){
String Boolean isuserexist=false;
String boolean firstnamevalid=false;
String boolean surnamevalid=false;
String boolean passwordvalid=false;
String boolean confirmpasswordvalid=false;
//null!=null
if(fname!=null){
 firstname=fname;
 firstnamevalid=true;
}
else
{
System.out.println("invalid firstname");
}
if(sname!=null)
{
surname=sname;
surnamevalid=true;
}
else
{
System.out.println("invalid surname');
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
if(cpwd!=null && cpwd==pwd)
{
confirmpassword=pwd;
confirmpasswordvalid=true;
}
else{
System.out.println("invalid confirm password");
}
if(firstnamevalid==true && surnamevalid=true && passwordvalid==true && confirmpasswordvalid==true)
{
isuserexist=true;
}
return isuserexist;
}
public static void getuserinfo(){
System.out.println("the given name is"+firstname);
System.out.println("the given name is"+surname);
System.out.println("the paword is " +password);
System.out.println("the confirm password is " +confirmpassword);

}