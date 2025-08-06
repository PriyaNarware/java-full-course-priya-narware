// import java.util.Scanner;

// public class simpleinterest {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         System.out.println("Welcome to simple interest calculator\n");
//         System.out.println("Please enter your principle amount Rs");
//         int principle = input.nextInt();
//         System.out.println("Now, tell me your  rate of interest:");
//         float rate = input.nextFloat();
//         System.out.println("Now , tell me for how many years of are you borrowing this money: ");
//         float years = input.nextFloat();


//         float interest = (principle * rate * years) / 100;
//         System.out.println("\n\n Your simple interest is rs:" + interest);
        
//     }
    
// }

import java.util.Scanner;

public class simpleinterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to simple interest calculator\n");
        System.out.print("Please enter your principle amount Rs");
        int principle = input.nextInt();
        System.out.print("Now, tell me your  rate of interest:");
        float rate = input.nextFloat();
        System.out.print("Now , tell me for how many years of are you borrowing this money: ");
        float years = input.nextFloat();


        double compInt = principle * Math.pow(1 + rate / 100, years);
        System.out.println("\n\n Your compound interest is Rs:" + compInt);
        
    }
    
}