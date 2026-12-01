public class operators {
    public static void main(String[] args) {

        int a = 10, b = 3;

        // 1) Arithmetic Operators
        System.out.println("Arithmetic Operators:");
        System.out.println(a + b);  // Addition: 13
        System.out.println(a - b);  // Subtraction: 7
        System.out.println(a * b);  // Multiplication: 30
        System.out.println(a / b);  // Division: 3
        System.out.println(a % b);  // Modulus: 1

        // 2) Unary Operators
        System.out.println("\nUnary Operators:");
        System.out.println(+a);     // Unary plus: 10
        System.out.println(-a);     // Unary minus: -10
        System.out.println(++a);    // Pre-increment: 11
        System.out.println(a++);    // Post-increment: 11
        System.out.println(--a);    // Pre-decrement: 11
        System.out.println(a--);    // Post-decrement: 11
        System.out.println(!true);  // Logical NOT: false
        System.out.println(~a);     // Bitwise complement: -11

        // 3) Assignment Operators
        System.out.println("\nAssignment Operators:");
        int c = 10;
        c += 5;
        System.out.println(c);      // 15
        c -= 3;
        System.out.println(c);      // 12
        c *= 2;
        System.out.println(c);      // 24
        c /= 4;
        System.out.println(c);      // 6
        c %= 4;
        System.out.println(c);      // 2

        // 4) Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println(a == b); // Equal to: false
        System.out.println(a != b); // Not equal to: true
        System.out.println(a > b);  // Greater than: true
        System.out.println(a < b);  // Less than: false
        System.out.println(a >= b); // Greater than or equal: true
        System.out.println(a <= b); // Less than or equal: false

        // 5) Logical Operators
        System.out.println("\nLogical Operators:");
        System.out.println(a > b && a > 5); // AND: true
        System.out.println(a < b || a > 5); // OR: true
        System.out.println(!(a > b));       // NOT: false

        // 6) Bitwise Operators
        System.out.println("\nBitwise Operators:");
        int x = 5, y = 3;
        System.out.println(x & y);  // AND: 1
        System.out.println(x | y);  // OR: 7
        System.out.println(x ^ y);  // XOR: 6
        System.out.println(~x);     // Complement: -6

        // 7) Shift Operators
        System.out.println("\nShift Operators:");
        int n = 8;
        System.out.println(n << 1);  // Left shift: 16
        System.out.println(n >> 1);  // Signed right shift: 4
        System.out.println(n >>> 1); // Unsigned right shift: 4

        // 8) Ternary Operator
        System.out.println("\nTernary Operator:");
        int max = (a > b) ? a : b;
        System.out.println(max);     // 12

        // 9) instanceof Operator
        System.out.println("\ninstanceof Operator:");
        String name = "Java";
        System.out.println(name instanceof String); // true
    }
}
