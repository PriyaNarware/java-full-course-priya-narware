// import java.util.Scanner;

// class Fibonacci {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("Welcome to Fibonacci Series");
//         System.out.print("Please enter the number up to which series has to be printed: ");
//         int num = input.nextInt();
//         System.out.println("Here is the Fibonacci Series");
//         printFibonacci(num);
//     }

//     public static void printFibonacci(int num) {
//         if (num < 0) return;
//         System.out.print("0 ");
//         if (num == 0) return;
//         System.out.print("1 ");

//         int first = 0, second = 1;
//         while (first + second <= num) {
//             int third = first + second;
//             System.out.print(third + " ");
//             first = second;
//             second = third;
//         }
//     }
// }

public class Fibonacci {
    public static void main(String[] args) {
        int n = 100; // number of terms
        int first = 0, second = 1;

        System.out.print("Fibonacci Series up to " + n + " terms: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
