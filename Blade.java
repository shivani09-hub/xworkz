class Blade{
String material;
double length;
double width;
String type;
Boolean isSharp;
double weight;
String brand;
public Blade(String material,double length,double width,String type,Boolean isSharp,double weight,String brand){
this.material=material;
this.length=length;
this.width=width;
this.type=type;
this.isSharp=isSharp;
this.weight=weight;
this.brand=brand;
}

public void getBladeInfo(){
System.out.println("material" +material);
System.out.println("length" +length);
System.out.println("width" +width);
System.out.println("type" +type);
System.out.println("isSharp" +isSharp);
System.out.println("weight" +weight);
System.out.println("brand" +brand);


}





}