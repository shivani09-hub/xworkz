class Blazer{

 String color;
String size;
String fabric;
double price;
Boolean isFormal;
String brand;

public Blazer(String color,String size,String fabric,double price,Boolean isFormal,String brand){
this.color=color;
this.size=size;
this.fabric=fabric;
this.price=price;
this.isFormal=isFormal;
this.brand=brand;
}
public void getBlazerInfo(){
System.out.println("Blazer color" +color);
System.out.println("Blazer size" +size);
System.out.println("Blazer fabric" +fabric);
System.out.println("Blazer price" +price);
System.out.println("Blazer isFormal" +isFormal);
System.out.println("Blazer brand" +brand);




}

}