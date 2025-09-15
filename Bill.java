/* 2. A grocery store application calculates the total bill by multiplying the price of an item (which is a double) with the quantity purchased (which is an int). After calculating the total, the application rounds the result to the nearest lower whole number for display.
*/

public class Bill{
public static void main(String[] args){
double item1=22.5,item2=22.1,item3=12;
int q1=1,q2=2,q3=3;
double bill=q1*item1+q2*item2+q3*item3;
System.out.println("Total Bill: "+bill);
System.out.println("Rounded off bill to lower whole number: "+(int)bill);
}
}