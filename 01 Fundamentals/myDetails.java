// Print your details -

/*
inputs:
name
role
age
section
course
*/

import java.util.Scanner;
class myDetails{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Your Role: ");
        long role = sc.nextLong();

        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Your Section: ");
        char section = sc.next().charAt(0);

        System.out.print("Enter Your Course: ");
        String course = sc.next();

        // Print my detalis -
        System.out.println("\nMy Details Are:");
        System.out.println(name);
        System.out.println(role);
        System.out.println(age);
        System.out.println(section);
        System.out.println(course);

    }
}




