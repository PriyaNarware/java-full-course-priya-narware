import java.util.Scanner;

public class swap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to swapping station\n\n");
        System.out.print("Enter a value of A: ");
        int a = input.nextInt();
        System.out.println("Enter a value of B: ");
        int b = input.nextInt();

        int c = a;
        a = b;
        b = c;


        System.out.println("Swapping done....");
        System.out.println("value of A is: " + a);
        System.out.println("value of B is: " + b);
        
    }


    
}
