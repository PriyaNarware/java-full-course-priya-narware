// import java.util.Scanner;

// class BitwiseAnd {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("Showcasing Bitwise And operator\n");
//         System.out.print("Please enter the first number: ");
//         int first = input.nextInt();
//         System.out.print("Now, enter the other number: ");
//         int second = input.nextInt();

//         int result = first & second;
//         System.out.println("Result is: " + result);
//     }
// }

// bitwise or

// import java.util.Scanner;

// class BitwiseOr {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("Showcasing Bitwise Or operator\n");
//         System.out.print("Please enter the first number: ");
//         int first = input.nextInt();
//         System.out.print("Now, enter the other number: ");
//         int second = input.nextInt();

//         int result = first | second;
//         System.out.println("Result is: " + result);
//     }
// }

//  bitwisexor
// import java.util.Scanner;

// class BitwiseXor {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("Showcasing Bitwise XOR operator\n");
//         System.out.print("Please enter the first number: ");
//         int first = input.nextInt();
//         System.out.print("Now, enter the other number: ");
//         int second = input.nextInt();

//         int result = first ^ second;
//         System.out.println("Result is: " + result);
//     }
// }
// bitwise complement
import java.util.Scanner;

class BitwiseCompliment {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to showcase of Not/Compliment Operator\n");
        System.out.print("Please enter your number");
        int num = input.nextInt();

        int result = ~num;
        System.out.println("Your result is: " + result);
    }
}