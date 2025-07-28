class marble{

 String color;
    double size;
    String material;
    String origin;
    double price;
public marble(String color,double size,String material,String origin,double price){
this.color=color;
this.size=size;
this.material=material;
this.origin=origin;
this.price=price;
}
public void getmarbleInfo(){
System.out.println("marble color" +color);
System.out.println("marble size" +size);
System.out.println("marble material" +material);
System.out.println("marble origin" +origin);
System.out.println("marble price" +price);
System.out.println("");
}




}