import java.util.Scanner;

public class FloatMultiplication {
    public static void main(String[] args) {
        System.out.println("we are doing float multiplication____!!");
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your first decimal number: ");
        double first = input.nextDouble();
        System.out.print("Now enter your second decimal number:");
        double second = input.nextDouble();

        double multi = first - second;

        System.out.println("multiplication is done :" + multi );

    }
    
}
