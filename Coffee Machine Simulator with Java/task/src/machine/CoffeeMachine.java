package machine;

import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        Scanner coffeeMachineScanner = new Scanner(System.in);
        System.out.println("Write how many ml of water the coffee machine has:");
        int water = coffeeMachineScanner.nextInt();
        System.out.println("Write how many ml of milk the coffee machine has:");
        int milk = coffeeMachineScanner.nextInt();
        System.out.println("Write how many grams of coffee beans the coffee machine has:");
        int coffeeBeans = coffeeMachineScanner.nextInt();
        System.out.println("Write how many cups of coffee you will need:");
        int cups = coffeeMachineScanner.nextInt();
        int maxCups = Math.min(water / 200, Math.min(milk / 50, coffeeBeans / 15));

        if (maxCups == cups) {
            System.out.println("Yes, I can make that amount of coffee");
        } else if (maxCups > cups) {
            System.out.println("Yes, I can make that amount of coffee (and even " + (maxCups - cups) + " more than that)");
        } else {
            System.out.println("No, I can make only " + maxCups + " cup(s) of coffee");
        }
    }
}
