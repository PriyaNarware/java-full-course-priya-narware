import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your Number that you want to print table of number..");
        int num = input.nextInt();
        MultiplicationTbale( num);


    }

    public static void MultiplicationTbale(int num) {
        int i = 1;
        while( i <= 10){
            System.out.println(  num + " X " +  i + " = " + (num * i));
            i++;

        }
    }
        
    
    
}
