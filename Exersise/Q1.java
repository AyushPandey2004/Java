/* Write a Program to Calculate Percentage of a given Student in CBSE Board Exam 
    His Marks from 5 Subject must be taken as input from keyboard and 
    Marks are out of 100 */

import java.util.*;
public class Q1{
    public static void main(String args[]){
        int Hindi,English,Math,Science,Social;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Marks of Hindi : ");
        Hindi = s.nextInt();
        System.out.println("Enter Marks of English : ");
        English = s.nextInt();
        System.out.println("Enter Marks of Math : ");
        Math = s.nextInt();
        System.out.println("Enter Marks of Science : ");
        Science = s.nextInt();
        System.out.println("Enter Marks of Social : ");
        Social = s.nextInt();
        int Total = Hindi + English + Math + Science + Social;
        if(Total>500){
            System.out.println("Wrong Marks on Subject");
        }
        else{
            float Percentage = (Total*100)/500;
            System.out.println("Percentage Obtain : "+Percentage);
        }
        s.close();
    }
}