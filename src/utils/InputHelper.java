package utils;

import java.util.Scanner;

public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt(String message){
        while (true){
            try{
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine());
            }catch (NumberFormatException e){
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public static String readString(String message){
        System.out.print(message);
        return scanner.nextLine();
    }

    public static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            if (input == null) {
                continue;
            }

            input = input.trim();

            if (input.length() > 0){
                return input;
            }

            System.out.println("Name cannot be empty. Please try again.");
        }
    }
}
