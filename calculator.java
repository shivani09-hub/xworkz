class calculator{

public static void main(String[] calc)
{
add(10,20);
add(30,50);
add(30,50);
add(60,56);
subtract(20,60);
subtract(70,40);
multiplication(30,90);
multiplication(10,40);
multiplication(10,80);
devide(40,89);
devide(56,90);
modulus(60,77);
modulus(78,89);
}
public static void add(int num1,int num2)
{
int total=num1+num2;
System.out.println(total);
}

public static void subtract(int num3,int num4){
int product=num3-num4;
System.out.println(product);
}
public static void Multiplication(int num5,int num6){
int product=num5-num6;
System.out.println(product);
}

public static void Multiplication(int num7,int num8){
int multi=num7*num8;
System.out.println(multi);
}
public static void devide(int num9,int num10){
int division=num9/num10;
System.out.println(division);
}
public static void modulus(int num11,int num12){
int module=num11/num12;
System.out.println(module);

}


}