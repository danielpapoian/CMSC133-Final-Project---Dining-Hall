package dining;
import java.util.ArrayList;
public class DiningHall {
	private String name;
	private ArrayList<MenuItem> menu;
	public DiningHall(String name) {
		this.name = name;
		menu = new ArrayList<>();
	}
	public String getName() {
		return this.name;
	}
	public void addMenuItem(MenuItem item) {
		menu.add(item);
	}
	public MenuItem findItem(String itemName) {
		for (int i = 0; i < menu.size(); i ++) {
			if (menu.get(i).getName().equals(itemName)) {
				return menu.get(i);
			}
		}
		return null;
	}
	public int placeOrder(Order order) {
		int waitTime = 0;
		if (order.getItems().size() == 0) {
			return 0;
		} else {
			waitTime = order.totalPrepTime(0);
			return waitTime;
		}
	}
	public String toString() {
		String result = "Name: " + name + " Menu: \n";
		for (int i = 0; i < menu.size(); i++) {
			result += menu.get(i) + "\n";
		}
		return result;
	}
}
