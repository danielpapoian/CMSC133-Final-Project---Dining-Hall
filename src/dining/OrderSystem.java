package dining;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
public class OrderSystem {
	private ArrayList<DiningHall> halls; 
	public OrderSystem() {
		this.halls = new ArrayList<>();
	}
	public DiningHall findHall(String name) {
		for (int i = 0; i < halls.size(); i++) {
			if (halls.get(i).getName().equals(name)) {
				return halls.get(i);
			}
		}
		return null;
	}
	public boolean loadMenu(String fileName) {
	    Scanner scanner;
	    try {
	        scanner = new Scanner(new File(fileName));
	        while (scanner.hasNext()) {
	            String hallName = scanner.nextLine().trim();
	            String type = scanner.next();
	            int prepTime = scanner.nextInt();
	            String itemName = scanner.nextLine().trim();

	            DiningHall hall = findHall(hallName);
	            if (hall == null) {
	                hall = new DiningHall(hallName);
	                halls.add(hall);
	            }

	            if (type.equals("Entree")) {
	                hall.addMenuItem(new Entree(itemName, prepTime));
	            } else {
	                hall.addMenuItem(new Side(itemName, prepTime));
	            }
	        }
	        scanner.close();
	        return true;
	    } catch (Exception e) {
	        System.err.println(e.getMessage());
	        return false;
	    }
	}

	
	public int placeOrder(Order order) {
		DiningHall hall = findHall(order.getHallName());
		if (hall == null) {
			return 0;
		}
		return hall.placeOrder(order);
	}
	public String toString() {
		String result = "";
		for (int i = 0; i < halls.size(); i++) {
			result += halls.get(i) + "\n";
		}
		return result;
	}
}
