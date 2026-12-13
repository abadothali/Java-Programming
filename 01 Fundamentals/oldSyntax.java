//  JAVA OLD SYNTAX BEFORE 2025

import java.util.Scanner;
public class oldSyntax {
    public static void main(String[] args) {
    

        // Objects -
        Scanner obj = new Scanner(System.in);

        // Variables | datatypes & Input | Output:
        System.out.print("Enter your name: ");
        String name = obj.nextLine();

        System.out.print("Enter your age: ");
        int age = obj.nextInt();

        System.out.print("Enter your height: ");
        float height = obj.nextFloat();

        System.out.print("Enter your role number: ");
        long role = obj.nextLong();

        System.out.print("Enter your section: ");
        char section = obj.next().charAt(0);

        System.out.print("You are student true | false: ");
        boolean isStudent = obj.nextBoolean();


        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
        System.out.println(role);        
        System.out.println(section);       
        System.out.println(isStudent);
    }
}
