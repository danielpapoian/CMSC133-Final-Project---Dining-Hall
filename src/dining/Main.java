package dining;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        OrderSystem system = new OrderSystem();

        if (!system.loadMenu("data/menu.txt")) {
            System.out.println("Can't load the menu");
            input.close();
            return;
        }

        System.out.println(system);
        System.out.print("Enter your name: ");
        String name = input.nextLine().trim();

        System.out.print("Which dining hall? ");
        DiningHall hall = system.findHall(input.nextLine().trim());

        while (hall == null) {
            System.out.print("That dining hall doesn't exist. Try again: ");
            hall = system.findHall(input.nextLine().trim());
        }

        Order order = new Order(name, hall.getName());
        System.out.println("\n" + hall);

        while (true) {
            System.out.print("Enter an item (or Done to finish): ");
            String itemName = input.nextLine().trim();

            if (itemName.equals("Done")) {
                break;
            }

            MenuItem item = hall.findItem(itemName);

            if (item == null) {
                System.out.println("That item isn't on the menu.");
            } else {
                order.addItem(item);
                System.out.println("Added " + item.getName() + ".");
            }
        }

        int prepTime = system.placeOrder(order);

        if (prepTime == 0) {
            System.out.println("Your order was empty, so nothing was placed.");
        } else {
            System.out.println("\nOrder placed!");
            System.out.println(order);
            System.out.println("Your food will be ready in about " + prepTime + " minutes.");
        }

        input.close();
    }
}