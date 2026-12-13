import java.util.Scanner;
public class calculator {
    public static void main(String args[]){
        Scanner Sc = new Scanner(System.in);

        // input first number from the user -
        System.out.print("Enter first number: ");
        int number1 = Sc.nextInt();


        // input second number from the user -
        System.out.print("Enter second number: ");
        int number2 = Sc.nextInt();

        // print additions of this two number -
        int sum = number1 + number2;
        System.out.println("Additions Of " + number1 + " and " + number2 + " is: " + sum);
        //System.out.printf("Addition of %d and %d is: %d", number1, number2, sum);

    }
}
