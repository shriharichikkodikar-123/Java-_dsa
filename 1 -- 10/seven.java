// import java.util.Scanner;
// public class seven {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();

//     switch (a) {
//         case 1:
//             System.out.println("Addition: " + (a + b));
//             break;
//         case 2:
//             System.out.println("Subtraction: " + (a - b));
//             break;
//         case 3:
//             System.out.println("Multiplication: " + (a * b));
//             break;
//         case 4:
//             if (b != 0) {
//                 System.out.println("Division: " + (a / b));
//             } else {
//                 System.out.println("Cannot divide by zero");
//             }
//             break;
//         default:
//             System.out.println("Invalid operation");
//     }
// }
// }

import java.util.Scanner;

public class seven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();
        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        System.out.println("Choose operation: 1:+  2:-  3:*  4:/  5:%");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        String operation;
        double result = 0;
        boolean valid = true;

        switch (choice) {
            case 1:
                operation = "Addition (+)";
                result = a + b;
                break;
            case 2:
                operation = "Subtraction (-)";
                result = a - b;
                break;
            case 3:
                operation = "Multiplication (*)";
                result = a * b;
                break;
            case 4:
                operation = "Division (/)";
                if (b != 0) {
                    result = (double) a / b;
                } else {
                    valid = false;
                }
                break;
            case 5:
                operation = "Modulo (%)";
                if (b != 0) {
                    result = a % b;
                } else {
                    valid = false;
                }
                break;
            default:
                operation = "Invalid";
                valid = false;
        }

        if (operation.equals("Invalid")) {
            System.out.println("Invalid operation choice.");
        } else if (!valid) {
            System.out.println(operation + ": Cannot divide by zero");
        } else {
            System.out.println(operation + ": " + result);
        }

        sc.close();
    }
}
