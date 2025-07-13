class ZomatoRunner {

     public static void main(String seva[]){
	    
		boolean userIsRegistered =   Zomato.registerUser("shivani","b","abcd","abcd");
	     System.out.println("Is USer Registered "+ userIsRegistered);
		 
		 
		    if(userIsRegistered)Zomato.getUserInfo();
	}


}