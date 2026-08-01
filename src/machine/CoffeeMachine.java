package machine;

import java.util.Scanner;

class Coffee {
    String coffeeType;
    int water;
    int milk;
    int coffeeBeans;
    int cost;

    Coffee(String coffeeType, int water, int milk, int coffeeBeans, int cost){
        this.coffeeType = coffeeType;
        this.water = water;
        this.milk = milk;
        this.coffeeBeans = coffeeBeans;
        this.cost = cost;
    }
}

public class CoffeeMachine {

    static Scanner coffeeMachineScanner = new Scanner(System.in);

    static int water = 400;
    static int milk = 540;
    static int coffeeBeans = 120;
    static int cups = 9;
    static int money = 550;
    static int coffeesMade = 0;

    static Boolean stopMachine = false;

    static Coffee espresso = new Coffee("espresso", 250, 0, 16, 4);
    static Coffee latte = new Coffee("latte", 350, 75, 20, 7);
    static Coffee cappuccino = new Coffee("cappuccino", 200, 100, 12, 6);

    public static void main(String[] args) {

        do {
            System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
            switch (coffeeMachineScanner.next()) {
                case "buy":
                    buy();
                    break;
                case "fill":
                    fill();
                    break;
                case "take":
                    take();
                    break;
                case "clean":
                    clean();
                    break;
                case "remaining":
                    coffeeMachineState(water, milk, coffeeBeans, cups, money);
                    break;
                case "exit":
                    stopMachine = true;
                    break;
            }
        } while (!stopMachine);

    }


    public static void coffeeMachineState(int water, int milk, int coffeeBeans, int cups, int money) {
        System.out.println("The coffee machine has:");
        System.out.println(water + " ml of water");
        System.out.println(milk + " ml of milk");
        System.out.println(coffeeBeans + " g of coffee beans");
        System.out.println(cups + " disposable cups");
        System.out.println("$" + money + " of money");
    }

    public static boolean hasEnoughResources(Coffee coffee) {
        return water >= coffee.water
                && milk >= coffee.milk
                && coffeeBeans >= coffee.coffeeBeans
                && cups >= 1;
    }

    public static void printMissingResource(Coffee coffee) {
        if (water < coffee.water) {
            System.out.println("Sorry, not enough water!");
        } else if (milk < coffee.milk) {
            System.out.println("Sorry, not enough milk!");
        } else if (coffeeBeans < coffee.coffeeBeans) {
            System.out.println("Sorry, not enough coffee beans!");
        } else if (cups < 1) {
            System.out.println("Sorry, not enough disposable cups!");
        }
    }

    public static void buy() {
        if (coffeesMade == 10) {
            System.out.println("I need cleaning!");
            return;
        }

        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:");
        String coffeeType = coffeeMachineScanner.next();

        switch (coffeeType) {
            case "1":
                if (hasEnoughResources(espresso)) {
                    water -= espresso.water;
                    coffeeBeans -= espresso.coffeeBeans;
                    money += espresso.cost;
                    cups--;
                    coffeesMade++;
                    System.out.println("I have enough resources, making you a coffee!");
                } else {
                    printMissingResource(espresso);
                }
                break;
            case "2":
                if (hasEnoughResources(latte)) {
                    water -= latte.water;
                    milk -= latte.milk;
                    coffeeBeans -= latte.coffeeBeans;
                    money += latte.cost;
                    cups--;
                    coffeesMade++;
                    System.out.println("I have enough resources, making you a coffee!");
                } else {
                    printMissingResource(latte);
                }
                break;
            case "3":
                if (hasEnoughResources(cappuccino)) {
                    water -= cappuccino.water;
                    milk -= cappuccino.milk;
                    coffeeBeans -= cappuccino.coffeeBeans;
                    money += cappuccino.cost;
                    cups--;
                    coffeesMade++;
                    System.out.println("I have enough resources, making you a coffee!");
                } else {
                    printMissingResource(cappuccino);
                }
                break;
            case "back":
                break;
            default:
                System.out.println("Invalid coffee type");
        }
    }

    public static void fill() {
        System.out.println("Write how many ml of water you want to add:");
        int waterToAdd = coffeeMachineScanner.nextInt();

        System.out.println("Write how many ml of milk you want to add:");
        int milkToAdd = coffeeMachineScanner.nextInt();

        System.out.println("Write how many grams of coffee beans you want to add:");
        int coffeeBeansToAdd = coffeeMachineScanner.nextInt();

        System.out.println("Write how many disposable cups you want to add:");
        int cupsToAdd = coffeeMachineScanner.nextInt();

        water += waterToAdd;
        milk += milkToAdd;
        coffeeBeans += coffeeBeansToAdd;
        cups += cupsToAdd;

    }

    public static void take() {
        System.out.println("I gave you $" + money);
        money = 0;
    }

    public static void clean() {
        coffeesMade = 0;
        System.out.println("I have been cleaned!");
    }
}
