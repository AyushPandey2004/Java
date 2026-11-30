// WAP TO Convert Kilometer to Miles.

import java.util.*;
public class Q4{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        float kilometer;
        System.out.println("Enter Kilometer : ");
        kilometer = s.nextInt();
        System.out.println("Miles : "+(kilometer*0.62));
        s.close();
    }
}