class customer1{



public static void buymovieticket(String movei,int tickets){
System.out.println("customer buy the ticket of movei" +movei);
theater.reserveseat(movei,tickets);
System.out.println("customer complete the buying the movie ticket of" +movei);
}
}