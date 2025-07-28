class fish{

  String name;
    String color;
    String type;
    String season;
    double price;

public fish(String name,String color,String type,String season,double price){
this.name=name;
this.color=color;
this.type=type;
this.season=season;
this.price=price;
}
public void getfishInfo(){

System.out.println("fish name" +name);
System.out.println("fish color" +color);
System.out.println("fish type" +type);
System.out.println("fish season" +season);
System.out.println("fish price" +price);

System.out.println("");

}

}