import java.util.Scanner;

public class Lcm {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to lcm checker----");
        System.out.println("Enter your first number");
        int first = input.nextInt();
        System.out.print("Please enter your second number: ");
        int second = input.nextInt();
        int lcm = lcm(first, second);
        System.out.println("Lcm of the two number is: " + lcm);

    }
    
    public static int lcm(int first, int second) {
        int i = 1;
        while(true){
            int factor = first * i;
            if(factor % second == 0) {
                return factor;
            }
            i++;
        }
        
    }
}
