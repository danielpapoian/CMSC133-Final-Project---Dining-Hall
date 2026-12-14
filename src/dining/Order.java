package dining;

import java.util.ArrayList;

//a student's order from the selected dining hall
public class Order {
	private String studentName;
	private String hallName;
	private ArrayList<MenuItem> items;

	// creates an empty order for a student at a hall
	public Order(String studentName, String hallName) {
		this.studentName = studentName;
		this.hallName = hallName;
		this.items = new ArrayList<>();
	}

	// adds an item to the order
	public void addItem(MenuItem item) {
		items.add(item);
	}

	// returns the student's name
	public String getStudentName() {
		return this.studentName;
	}

	// return the hall name
	public String getHallName() {
		return this.hallName;
	}

	// returns the items in the order
	public ArrayList<MenuItem> getItems() {
		return items;
	}

	// adds up the prep times recursively, starting the index
	public int totalPrepTime(int index) {
		if (index == items.size()) {
			return 0;
		}
		return items.get(index).getPrepTime() + totalPrepTime(index + 1);
	}

	// returns all of the order details and total time
	public String toString() {
		String result = "Name: " + this.getStudentName() + ", Hall: " + this.getHallName() + "\n";
		for (int i = 0; i < items.size(); i++) {
			result += items.get(i) + "\n";
		}
		result += "Total time: " + totalPrepTime(0) + " min";
		return result;
	}
}
