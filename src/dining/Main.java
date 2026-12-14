package dining;

import java.util.Scanner;

//runs the overall dining hall ordering, allows user input for ordering 
public class Main {
	// loads the menu, takes the order, and shows the prep time
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		OrderSystem system = new OrderSystem();
		// load the menu
		if (!system.loadMenu("data/menu.txt")) {
			System.out.println("Can't load the menu");
			input.close();
			return;
		}
		System.out.println(system);
		// get the students name
		System.out.print("Enter your name: ");
		String name = input.nextLine().trim();
		// choose a dining hall
		System.out.print("Which dining hall? ");
		DiningHall hall = system.findHall(input.nextLine().trim());

		while (hall == null) {
			System.out.print("That dining hall doesn't exist. Try again: ");
			hall = system.findHall(input.nextLine().trim());
		}

		Order order = new Order(name, hall.getName());
		System.out.println("\n" + hall);
		// add items until the student types "Done"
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
		// place the order, show the result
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