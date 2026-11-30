// WAP to sum three numbers in java

import java.util.*;
public class Q1{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n1,n2,n3;
        System.out.println("Enter First Number : ");
        n1=s.nextInt();
        System.out.println("Enter Second Number : ");
        n2=s.nextInt();
        System.out.println("Enter Third Number ; ");
        n3=s.nextInt();
        System.out.println("Sum of These Three Numbers : "+(n1+n2+n3));
        s.close();
    }
}