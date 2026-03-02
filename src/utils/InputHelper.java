package utils;

import java.util.Scanner;

public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt(String message){
        while (true){
            try{
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());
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

            if (!input.isEmpty()){
                return input;
            }

            System.out.println("Name cannot be empty. Please try again.");
        }
    }

    public static double readPositiveDouble(String message){
        while (true){
            try {
                System.out.println(message);
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value <= 0){
                    System.out.println("Amount must be greater than 0.");
                    continue;
                }
                return value;
            }catch (NumberFormatException e){
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public static int readChoice(String message, int min, int max) {
        while (true) {
            try {
                System.out.print(message);
                int choice = Integer.parseInt(scanner.nextLine().trim());

                if (choice < min || choice > max) {
                    System.out.println("Please choose between " + min + " and " + max + ".");
                    continue;
                }

                return choice;

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
