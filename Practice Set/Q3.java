// WAP which ask the user to enter his/her name and greet them with "Hello <name> , have a good day"text

import java.util.*;
public class Q3{
    public static void main(String args[]){
        String name;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Your Name : ");
        name = s.nextLine();
        System.out.println("Hello "+name+" , have a good day .");
        s.close();
    }
}