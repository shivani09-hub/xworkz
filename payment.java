class payment{



public static void processpayment(String movei,int tickets){
System.out.println("payment is started to buy the ticket of movei" + movei);
eticket.generate(movei,tickets);
System.out.println("payment is ended to buy the ticket of movei" + movei);
}
}