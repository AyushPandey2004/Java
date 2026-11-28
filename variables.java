public class variables {

    // Instance Variable
    int studentAge = 20;

    // Static Variable
    static String collegeName = "DAV College";

    public static void main(String[] args) {

        // Local Variables
        int marks = 85;

        // Valid Variable Naming Examples
        int age = 20;
        int age2 = 21;
        int _number = 10;
        int $salary = 50000;
        int studentMarks = 90;

        // Printing Local Variables
        System.out.println("Marks: " + marks);

        // Printing Static Variable
        System.out.println("College: " + collegeName);

        // Creating Object to Access Instance Variable
        variables obj = new variables();
        System.out.println("Student Age: " + obj.studentAge);
    }
}
