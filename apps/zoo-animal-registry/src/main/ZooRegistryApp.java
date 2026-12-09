package main;

import java.util.Scanner;

public class ZooRegistryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Zoo zoo = new Zoo();

        System.out.println("Please, name the zoo:");
        String inputZoo = scanner.nextLine();

        while(true) {
            System.out.println("1) Create a new animal, 2) List all animals, 3) Run animals, 0) End the program");
            int choice = scanner.nextInt();
            if (scanner.hasNextLine()) scanner.nextLine();

            if (choice == 1) {
                System.out.println("What species?");
                String inputSpecies = scanner.nextLine();
                System.out.println("Enter the name of the animal:");
                String inputName = scanner.nextLine();
                System.out.println("Enter the age of the animal:");
                String inputAge = scanner.nextLine();
                zoo.addAnimal(inputSpecies, inputName, inputAge);
            }

            else if (choice == 2) {
                zoo.listAnimal(inputZoo);
            }

            else if (choice == 3) {
                System.out.println("How many laps?");
                int laps = scanner.nextInt();
                scanner.nextLine();
                zoo.runAnimal(laps);
            }

            else if (choice == 0) {
                System.out.println("Thank you for using the program.");
                scanner.close();
                break;
            }

            else {
                System.out.println("Wrong input value");
            }
        }
    }
}