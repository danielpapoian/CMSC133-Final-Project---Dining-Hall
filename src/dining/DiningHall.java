package dining;

import java.util.ArrayList;

//a dining hall and it's menu
public class DiningHall {
	private String name;
	private ArrayList<MenuItem> menu;

	// creates a hall with an empty menu
	public DiningHall(String name) {
		this.name = name;
		menu = new ArrayList<>();
	}

	// returns the hall's name
	public String getName() {
		return this.name;
	}

	// adds an item to the menu
	public void addMenuItem(MenuItem item) {
		menu.add(item);
	}

	// finds a menu item by name, or returns null
	public MenuItem findItem(String itemName) {
		for (int i = 0; i < menu.size(); i++) {
			if (menu.get(i).getName().equals(itemName)) {
				return menu.get(i);
			}
		}
		return null;
	}

	// returns the order's prep time, or 0 if it's empty
	public int placeOrder(Order order) {
		int waitTime = 0;
		if (order.getItems().size() == 0) {
			return 0;
		} else {
			waitTime = order.totalPrepTime(0);
			return waitTime;
		}
	}

	// returns the hall's name and its menu
	public String toString() {
		String result = "Name: " + name + " Menu: \n";
		for (int i = 0; i < menu.size(); i++) {
			result += menu.get(i) + "\n";
		}
		return result;
	}
}
