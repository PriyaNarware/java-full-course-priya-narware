import  java.util.Scanner;

public class perimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to perimeter calculator");
        System.out.println("Enter all 4 sides of your perimeter: ");

        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        double d = input.nextDouble();




        
        double perimeter = a+b+c+d;
        System.out.println("perimeter of your rectangle is:" + perimeter  +" cm");
        System.out.println("perimeter calculated successfully....!!!2");

    }
    
}
