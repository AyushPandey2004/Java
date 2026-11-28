public class datatypes {

    public static void main(String[] args) {

        // 1. Primitive Data Types

        byte a = 100;                 // Stores small integer values
        short b = 1000;               // Stores integer values
        int age = 20;                 // Stores whole numbers
        long population = 100000L;    // Stores large whole numbers

        float percentage = 85.5f;     // Stores decimal values
        double salary = 25000.75;     // Stores decimal values with more precision

        char grade = 'A';             // Stores a single character
        boolean isPassed = true;      // Stores true or false

        // 2. Non-Primitive Data Types

        String name = "Ayush";        // Stores text

        int[] marks = {80, 85, 90};   // Stores multiple values of the same type

        // Creating an object of Student class
        Student student = new Student();

        // Printing Primitive Data Types

        System.out.println("Byte: " + a);
        System.out.println("Short: " + b);
        System.out.println("Age: " + age);
        System.out.println("Population: " + population);
        System.out.println("Percentage: " + percentage);
        System.out.println("Salary: " + salary);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + isPassed);

        // Printing Non-Primitive Data Types

        System.out.println("Name: " + name);
        System.out.println("First Mark: " + marks[0]);
        System.out.println("Student Name: " + student.studentName);
    }
}

// Class example
class Student {
    String studentName = "Rahul";
}
