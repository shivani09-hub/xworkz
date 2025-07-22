class BillRunner{
public static void main(String[] args){

System.out.println("main Started");
Bill firstBill=new Bill();
firstBill. billid=1;
firstBill.billAmountWithTax=120.89;
firstBill.planType="monthly plan";
firstBill.billIssueDate="01/01/2025";
firstBill.paymentMethod="credit card";
firstBill.billDueDate="02/01/2025";
firstBill.isTaxInclusive=true;
firstBill.isBillPaid=true;
firstBill.isBillOverDue=false;
System.out.println("the first bill is" +firstBill.billid);
System.out.println("the first bill is" +firstBill.billAmountWithTax);
System.out.println("the first bill is" +firstBill.planType);
System.out.println("the first bill is" +firstBill.billIssueDate);
System.out.println("the first bill is" +firstBill.paymentMethod);
System.out.println("the first bill is" +firstBill.billDueDate);
System.out.println("the first bill is" +firstBill.isTaxInclusive);
System.out.println("the first bill is" +firstBill.isBillPaid);
System.out.println("the first bill is" +firstBill.isBillOverDue);
System.out.println(" \n   ");



Bill secondBill=new Bill();
secondBill. billid=2;
secondBill.billAmountWithTax=130.89;
secondBill.planType="monthly plan";
secondBill.billIssueDate="02/02/2025";
secondBill.paymentMethod="online";
secondBill.billDueDate="02/03/2025";
secondBill.isTaxInclusive=true;
secondBill.isBillPaid=false;
secondBill.isBillOverDue=false;
System.out.println("the second bill is" +secondBill.billid);
System.out.println("the second bill is" +secondBill.billAmountWithTax);
System.out.println("the second bill is" +secondBill.planType);
System.out.println("the second bill is" +secondBill.billIssueDate);
System.out.println("the second bill is" +secondBill.paymentMethod);
System.out.println("the second bill is" +secondBill.billDueDate);
System.out.println("the second bill is" +secondBill.isTaxInclusive);
System.out.println("the second bill is" +secondBill.isBillPaid);
System.out.println("the second bill is" +secondBill.isBillOverDue);
System.out.println(" \n   ");


Bill thirdBill=new Bill();
thirdBill. billid=3;
thirdBill.billAmountWithTax=150.89;
thirdBill.planType="weekly";
thirdBill.billIssueDate="02/01/2025";
thirdBill.paymentMethod="cash";
thirdBill.billDueDate="04/03/2025";
thirdBill.isTaxInclusive=true;
thirdBill.isBillPaid=true;
thirdBill.isBillOverDue=false;
System.out.println("the third bill is" +thirdBill.billid);
System.out.println("the third bill is" +thirdBill.billAmountWithTax);
System.out.println("the third bill is" +thirdBill.planType);
System.out.println("the third bill is" +thirdBill.billIssueDate);
System.out.println("the third bill is" +thirdBill.paymentMethod);
System.out.println("the third bill is" +thirdBill.billDueDate);
System.out.println("the third bill is" +thirdBill.isTaxInclusive);
System.out.println("the third bill is" +thirdBill.isBillPaid);
System.out.println("the third bill is" +thirdBill.isBillOverDue);
System.out.println(" \n   ");


Bill fourthBill=new Bill();
fourthBill. billid=4;
fourthBill.billAmountWithTax=200.67;
fourthBill.planType="monthly plan";
fourthBill.billIssueDate="03/02/2025";
fourthBill.paymentMethod="online";
fourthBill.billDueDate="03/03/2025";
fourthBill.isTaxInclusive=true;
fourthBill.isBillPaid=true;
fourthBill.isBillOverDue=true;
System.out.println("the forth bill is" +fourthBill.billid);
System.out.println("the fourth bill is" +fourthBill.billAmountWithTax);
System.out.println("the fourth bill is" +fourthBill.planType);
System.out.println("the fourth bill is" +fourthBill.billIssueDate);
System.out.println("the fourth bill is" +fourthBill.paymentMethod);
System.out.println("the fourth bill is" +fourthBill.billDueDate);
System.out.println("the fourth bill is" +fourthBill.isTaxInclusive);
System.out.println("the fourtth bill is" +fourthBill.isBillPaid);
System.out.println("the fourth bill is" +fourthBill.isBillOverDue);
System.out.println(" \n   ");


Bill fifthBill=new Bill();
fifthBill. billid=5;
fifthBill.billAmountWithTax=190.56;
fifthBill.planType="quaterly";
fifthBill.billIssueDate="02/01/2025";
fifthBill.paymentMethod="credit card";
fifthBill.billDueDate="03/04/2025";
fifthBill.isTaxInclusive=true;
fifthBill.isBillPaid=false;
fifthBill.isBillOverDue=false;
System.out.println("the fifth bill is" +fifthBill.billid);
System.out.println("the fifth bill is" +fifthBill.billAmountWithTax);
System.out.println("the fifth bill is" +fifthBill.planType);
System.out.println("the fifth bill is" +fifthBill.billIssueDate);
System.out.println("the fifth bill is" +fifthBill.paymentMethod);
System.out.println("the fifth bill is" +fifthBill.billDueDate);
System.out.println("the fifth bill is" +fifthBill.isTaxInclusive);
System.out.println("the fifth bill is" +fifthBill.isBillPaid);
System.out.println("the fifth bill is" +fifthBill.isBillOverDue);
System.out.println(" \n   ");


Bill sixthBill=new Bill();
sixthBill. billid=6;
sixthBill.billAmountWithTax=45.67;
sixthBill.planType="weekly";
sixthBill.billIssueDate="03/04/2025";
sixthBill.paymentMethod="cash";
sixthBill.billDueDate="03/05/2025";
sixthBill.isTaxInclusive=false;
sixthBill.isBillPaid=true;
sixthBill.isBillOverDue=true;
System.out.println("the sixth bill is" +sixthBill.billid);
System.out.println("the sixth bill is" +sixthBill.billAmountWithTax);
System.out.println("the sixth bill is" +sixthBill.planType);
System.out.println("the sixth bill is" +sixthBill.billIssueDate);
System.out.println("the sixth bill is" +sixthBill.paymentMethod);
System.out.println("the sixth bill is" +sixthBill.billDueDate);
System.out.println("the sixth bill is" +sixthBill.isTaxInclusive);
System.out.println("the sixth bill is" +sixthBill.isBillPaid);
System.out.println("the sixth bill is" +sixthBill.isBillOverDue);
System.out.println(" \n   ");


Bill seventhBill=new Bill();
seventhBill. billid=7;
seventhBill.billAmountWithTax=170.88;
seventhBill.planType="quaterly";
seventhBill.billIssueDate="01/03/2025";
seventhBill.paymentMethod="credit card";
seventhBill.billDueDate="04/05/2025";
seventhBill.isTaxInclusive=true;
seventhBill.isBillPaid=false;
seventhBill.isBillOverDue=false;
System.out.println("the seventh bill is" +seventhBill.billid);
System.out.println("the seventh bill is" +seventhBill.billAmountWithTax);
System.out.println("the seventhj bill is" +seventhBill.planType);
System.out.println("the seveth bill is" +seventhBill.billIssueDate);
System.out.println("the seventh bill is" +seventhBill.paymentMethod);
System.out.println("the seventh bill is" +seventhBill.billDueDate);
System.out.println("the seventh bill is" +seventhBill.isTaxInclusive);
System.out.println("the seventh bill is" +seventhBill.isBillPaid);
System.out.println("the seventh bill is" +seventhBill.isBillOverDue);
System.out.println(" \n   ");



Bill eighthBill=new Bill();
eighthBill. billid=8;
eighthBill.billAmountWithTax=150.67;
eighthBill.planType="weekly";
eighthBill.billIssueDate="01/06/2025";
eighthBill.paymentMethod="credit card";
eighthBill.billDueDate="02/07/2025";
eighthBill.isTaxInclusive=true;
eighthBill.isBillPaid=true;
eighthBill.isBillOverDue=false;
System.out.println("the eigth bill is" +eighthBill.billid);
System.out.println("the eighth bill is" +eighthBill.billAmountWithTax);
System.out.println("the eighth bill is" +eighthBill.planType);
System.out.println("the eighth bill is" +eighthBill.billIssueDate);
System.out.println("the eighth bill is" +eighthBill.paymentMethod);
System.out.println("the eighth bill is" +eighthBill.billDueDate);
System.out.println("the eighth bill is" +eighthBill.isTaxInclusive);
System.out.println("the eighth bill is" +eighthBill.isBillPaid);
System.out.println("the eighth bill is" +eighthBill.isBillOverDue);
System.out.println(" \n   ");


Bill ninthBill=new Bill();
ninthBill. billid=9;
ninthBill.billAmountWithTax=111.89;
ninthBill.planType="monthly plan";
ninthBill.billIssueDate="05/06/2025";
ninthBill.paymentMethod="credit card";
ninthBill.billDueDate="02/07/2025";
ninthBill.isTaxInclusive=true;
ninthBill.isBillPaid=true;
ninthBill.isBillOverDue=true;
System.out.println("the ninth bill is" +ninthBill.billid);
System.out.println("the ninth bill is" +ninthBill.billAmountWithTax);
System.out.println("the ninth bill is" +ninthBill.planType);
System.out.println("the ninth bill is" +ninthBill.billIssueDate);
System.out.println("the ninth bill is" +ninthBill.paymentMethod);
System.out.println("the ninth bill is" +ninthBill.billDueDate);
System.out.println("the ninth bill is" +ninthBill.isTaxInclusive);
System.out.println("the nimth bill is" +ninthBill.isBillPaid);
System.out.println("the ninth bill is" +ninthBill.isBillOverDue);
System.out.println(" \n   ");


Bill tenthBill=new Bill();
tenthBill. billid=10;
tenthBill.billAmountWithTax=150.89;
tenthBill.planType="monthly plan";
tenthBill.billIssueDate="01/07/2025";
tenthBill.paymentMethod="online";
tenthBill.billDueDate="02/08/2025";
tenthBill.isTaxInclusive=true;
tenthBill.isBillPaid=true;
tenthBill.isBillOverDue=false;
System.out.println("the first bill is" +tenthBill.billid);
System.out.println("the first bill is" +tenthBill.billAmountWithTax);
System.out.println("the first bill is" +tenthBill.planType);
System.out.println("the first bill is" +tenthBill.billIssueDate);
System.out.println("the first bill is" +tenthBill.paymentMethod);
System.out.println("the first bill is" +tenthBill.billDueDate);
System.out.println("the first bill is" +tenthBill.isTaxInclusive);
System.out.println("the first bill is" +tenthBill.isBillPaid);
System.out.println("the first bill is" +tenthBill.isBillOverDue);
System.out.println(" \n   ");





System.out.println("main ended");





}
}