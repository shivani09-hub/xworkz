class productbuyer{
public static void buy(String pname,int quality){
System.out.println("customer buy the product" +pname);
productdeployment.deploy(pname,quality);
System.out.println("customer  compltea the buying of  the product" +pname);
}
}