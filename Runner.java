package Pet;

import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        // First pet using the default constructor.
        Pet p1 = new Pet();
        System.out.println(p1.toString());
        System.out.println();

        // Second pet using the custom constructor.
        Pet p2 = new Pet("Buster", "Dog", 11);
        System.out.println(p2.toString());
        System.out.println();

        // Get information for the third pet.
        System.out.println("Enter animal type:");
        String type = scnr.nextLine().toLowerCase();

        System.out.println("Enter animal name:");
        String name = scnr.nextLine();

        System.out.println("Enter animal age:");
        int age = scnr.nextInt();

        // Create a pet using the user's input.
        Pet p3 = new Pet(name, type, age);
        System.out.println();
        System.out.println(p3.toString());

        scnr.close();
    }
}
