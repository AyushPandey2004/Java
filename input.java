import java.util.*;

public class input {

    public static void main(String[] args) {

        // Scanner object create kar rahe hain
        Scanner sc = new Scanner(System.in);

        // User se name input le rahe hain
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // User se age input le rahe hain
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Output display kar rahe hain
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

        // Ab Check karte hai ki integer input aa raha h ki nhi
        boolean check ;
        System.out.println("Enter Integer : ");
        check = sc.hasNextInt();
        System.out.println("Is Integer : "+check);

        // Scanner close kar rahe hain
        sc.close();
    }
}