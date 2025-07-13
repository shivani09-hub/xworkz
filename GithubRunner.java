class GithubRunner{

public static void main(String args[])
{
Boolean userisregister=Github.registeruser("ranju","b","udupi","shivani","shivani");
System.out.println("the user is register" +userisregister);
if(userisregister)Github.getuserinfo();
}



}