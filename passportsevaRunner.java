class PassportSevaRunner {

     public static void main(String seva[]){
	    
		boolean userIsRegistered =   PassportSeva.registerUser("shivani","b","abcd","abcd");
	     System.out.println("Is USer Registered "+ userIsRegistered);
		 
		 
		    if(userIsRegistered)PassportSeva.getUserInfo();
	}


}