// import java.util.Scanner;

// public class Leftshift {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("Welcome to showcase Leftshift Operator\n");
//         System.out.print("please enter your number ");
//         int num = input.nextInt();

//         int result = num << 4;
//         System.out.print("your result is: " + result);
//     }
    
// }

// rightshift
import java.util.Scanner;

class RightShift {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to showcase RightShift Operator\n");
        System.out.print("Please enter your number ");
        int num = input.nextInt();

        int result = num >> 1;
        System.out.println("Your result is: " + result);
    }
}