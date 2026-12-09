package main;

import java.util.Scanner;

public class KeyboardPianoApp {

    public static void main(String[] args) {
        Piano.showKeyMapping();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter keys: ");
        String input = scanner.nextLine();

        Piano.playSequence(input);

        scanner.close();
    }
}
