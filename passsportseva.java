
class passsportseva{
static String firstname;
static String surname;
public static Boolean registeredUser(String fname,String sname){
String Boolean isuserexist=false;
String boolean firstnamevalid=false;
String boolean surnamevalid=false;
if(fname!=null){
 firstname=fname;
 firstnamevalid=true;

}
if(sname!=null)
{
surname=sname;
surnamevalid=true;
}
if(firstnamevalid==true && surnamevalid=true)
{
isuserexist=true;
}
return isuserexist;
}
public static void getuserinfo(){
System.out.println("the given name is"+firstname);
System.out.println("the given name is"+surname);


}