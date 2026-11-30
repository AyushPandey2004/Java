// WAP to check wheather the user enterd number is integer or not.

import java.util.*;
public class Q5{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        boolean check;
        System.out.println("Enter a Integer : ");
        check = s.hasNextInt();
        System.out.println("Is Integer : "+check);
        s.close();
    }
}