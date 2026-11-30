// WAP to calculate CGPA of three subject out of 100.

import java.util.*;
public class Q2{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in); 
        int n1,n2,n3;
        System.out.println("Enter Marks of First Subject : ");
        n1 = s.nextInt();
        System.out.println("Enter Marks of Second Subject : ");
        n2 = s.nextInt();
        System.out.println("Enter Marks of Third Subject : ");
        n3 = s.nextInt();
        int total = n1+n2+n3;
        if(total>300){
            System.out.println("Wronmg Marks");
        }
        else{
            float per = (total*100)/300;
            float cgpa = per/9;
            System.out.println("CGPA Obtained : "+cgpa);
        }
        s.close();
}
}