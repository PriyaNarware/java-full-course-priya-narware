import java.util.Scanner;

public class GreatestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to greatest number cheker...");
        System.out.print("please enter your first number:  ");
        int first = input.nextInt();
        System.out.println("Now, Enter Your Second number: ");
        int second = input.nextInt();
        System.out.println("Finally enter your third number: ");
        int third = input.nextInt();


        if(first >= second || first  >= third ){
            System.out.println("first number is greatest ...");
        } else if (second >= third){
            System.out.println("second number is greatest...");
        }else {
            System.out.println("third number is greatest number...");
        }

        }
    }