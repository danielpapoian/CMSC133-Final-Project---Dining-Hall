package dining;

import java.util.ArrayList;

// Order class for returning all the information about the order, including the student's name, the hall's name, 
//which items the student ordered, and the total time the order will take
public class Order {
	private String studentName;
	private String hallName;
	private ArrayList<MenuItem> items;

	public Order(String studentName, String hallName) {
		this.studentName = studentName;
		this.hallName = hallName;
		this.items = new ArrayList<>();
	}

	public void addItem(MenuItem item) {
		items.add(item);
	}

	public String getStudentName() {
		return this.studentName;
	}

	public String getHallName() {
		return this.hallName;
	}

	public ArrayList<MenuItem> getItems() {
		return items;
	}

	public int totalPrepTime(int index) {
		if (index == items.size()) {
			return 0;
		}
		return items.get(index).getPrepTime() + totalPrepTime(index + 1);
	}

	public String toString() {
		String result = "Name: " + this.getStudentName() + ", Hall: " + this.getHallName() + "\n";
		for (int i = 0; i < items.size(); i++) {
			result += items.get(i) + "\n";
		}
		result += "Total time: " + totalPrepTime(0) + " min";
		return result;
	}
}
