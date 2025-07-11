class facebook{

static String firstname;
static String lastname;
public static Boolean registeruser(String fname,String lname){
boolean isuserregistered=false;
boolean firstnamevalid=false;
boolean lastnamevalid=false;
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
isuserregistered=true;
}
return isuserregistered;
}
public static void getuserinfo(){
System.out.println("the first name is " + firstname);
System.out.println("the lastname is " + lastname);

}


}