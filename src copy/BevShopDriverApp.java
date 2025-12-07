/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: Is the interactive drive that lets the guest order from the terminal
* Due: 12/07/2025
 * Platform/compiler: IntelliJ IDEA CE
* I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 Print your Name here: David Sandoval
*/

import java.util.Scanner;

public class BevShopDriverApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BevShop shop = new BevShop();
        boolean continueOrdering = true;

        System.out.println("Welcome to the Bradley BevShop");

        while (continueOrdering) {
            System.out.println("\n--- Start a new order ---");


            System.out.print("Would you please enter your name: ");
            String name = sc.nextLine();


            int age = getIntInput(sc, "Would you please enter your age: ", 0, 150);

            System.out.println("The minimum age to order alcohol drink is " + BevShopInterface.MIN_AGE_FOR_ALCOHOL);


            int time = getIntInput(sc, "Enter order time (8-23): ",
                    BevShopInterface.MIN_TIME, BevShopInterface.MAX_TIME);


            Day day = null;
            while (day == null) {
                System.out.print("Enter day of order (MONDAY-SUNDAY): ");
                String dayInput = sc.nextLine().toUpperCase();
                try {
                    day = Day.valueOf(dayInput);
                } catch (Exception e) {
                    System.out.println("Invalid day! Try again.");
                }
            }


            shop.startNewOrder(time, day, name, age);
            System.out.println("The current order is in process, guests can have at most "
                    + BevShopInterface.MAX_ORDER_FOR_ALCOHOL + " alcoholic beverages.");

            boolean addingDrinks = true;
            while (addingDrinks) {
                int currentDrinkCount = shop.getCurrentOrder().getBeverages().size();
                if (currentDrinkCount >= 4) {
                    System.out.println("You have reached the maximum number of drinks for this order.");
                    break;
                }


                System.out.println("\nChoose beverage type to add:");
                System.out.println("1. Coffee");
                System.out.println("2. Smoothie");
                System.out.println("3. Alcohol");
                System.out.println("4. Finish order");

                int choice = getIntInput(sc, "Enter choice: ", 1, 4);

                switch (choice) {
                    case 1:
                        System.out.print("Enter coffee name: ");
                        String coffeeName = sc.nextLine();
                        Size coffeeSize = getSizeFromUser(sc);
                        boolean extraShot = getBooleanInput(sc, "Would you like an extra shot? (true/false): ");
                        boolean extraSyrup = getBooleanInput(sc, "Would you like extra syrup? (true/false): ");
                        shop.processCoffeeOrder(coffeeName, coffeeSize, extraShot, extraSyrup);
                        break;

                    case 2:
                        System.out.print("Enter smoothie name: ");
                        String smoothieName = sc.nextLine();
                        Size smoothieSize = getSizeFromUser(sc);
                        int fruits = getIntInput(sc, "How many number of fruits would you like: ", 0, BevShopInterface.MAX_FRUIT);
                        if (shop.isMaxFruit(fruits)) {
                            System.out.println("You reached a Maximum number of fruits");
                            break;
                        }
                        boolean addProtein = getBooleanInput(sc, "Add protein scoop? (true/false): ");
                        shop.processSmoothieOrder(smoothieName, smoothieSize, fruits, addProtein);
                        break;

                    case 3:
                        if (age < BevShopInterface.MIN_AGE_FOR_ALCOHOL) {
                            System.out.println("Your age is not appropriate for alcohol!!");
                            break;
                        }
                        if (!shop.isEligibleForMore()) {
                            System.out.println("You have a maximum alcohol drinks for this order.");
                            break;
                        }
                        System.out.print("Enter alcohol name: ");
                        String alcName = sc.nextLine();
                        Size alcSize = getSizeFromUser(sc);
                        shop.processAlcoholOrder(alcName, alcSize);
                        System.out.println("Your current alcohol drink order is " + shop.getNumOfAlcoholDrink());
                        break;

                    case 4:
                        addingDrinks = false;
                        break;
                }


                int drinkCount = shop.getCurrentOrder().getBeverages().size();
                if (drinkCount > 0 && drinkCount <= 4) {
                    String ordinal = switch (drinkCount) {
                        case 1 -> "first";
                        case 2 -> "second";
                        case 3 -> "third";
                        case 4 -> "fourth";
                        default -> "";
                    };
                    System.out.println("The current order of drinks is " + drinkCount + " (max is 4)");
                    if (drinkCount <= 4) {
                        System.out.println("Would you please add a " + ordinal + " drink?");
                    }
                    System.out.println("Your Total Price on the Order is: " + shop.getCurrentOrder().calcOrderTotal());
                }
            }

            System.out.println("\nTotal price on this Order: " + shop.getCurrentOrder().calcOrderTotal());
            continueOrdering = getBooleanInput(sc, "Would you please start a new order? (true/false): ");
        }


        System.out.println("\n--- All Orders ---");
        System.out.println(shop);
        System.out.println("Total amount for all Orders: " + shop.totalMonthlySale());
        sc.close();
    }




    private static int getIntInput(Scanner sc, String prompt, int min, int max) {
        int value = -1;
        while (value < min || value > max) {
            System.out.print(prompt);
            String line = sc.nextLine();
            try {
                value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Value must be between " + min + " and " + max + ". Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        return value;
    }


    private static boolean getBooleanInput(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().toLowerCase();
            if (line.equals("true")) return true;
            if (line.equals("false")) return false;
            System.out.println("Invalid input! Enter true or false.");
        }
    }


    private static Size getSizeFromUser(Scanner sc) {
        Size size = null;
        while (size == null) {
            System.out.print("Enter size (SMALL, MEDIUM, LARGE): ");
            String input = sc.nextLine().toUpperCase();
            try {
                size = Size.valueOf(input);
            } catch (Exception e) {
                System.out.println("Invalid size! Try again.");
            }
        }
        return size;
    }
}
