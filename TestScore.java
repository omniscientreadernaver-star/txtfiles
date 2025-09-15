/* 1. A school management system calculates a student's average score across three tests. The scores are stored as integers, but the average is computed as a decimal (floating-point value). For display purposes, the average is also shown as a whole number by rounding down.
*/

public class TestScore{
public static void main(String[] args){
int s1=10,s2=20,s3=38;
float avg=(s1+s2+s3)/3.0f;
System.out.println("Avg Score: "+avg);
System.out.println("Rounded-off Score: "+Math.round(avg));
//System.out.println((int)avg); //incorrect
}
}

