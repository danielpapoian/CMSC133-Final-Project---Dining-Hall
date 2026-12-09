package dining;

public class Main {
	public static void main(String args[]) {
		Entree burgers = new Entree("burgers", 8);
		//System.out.println(burgers);
		Side fries = new Side("fries", 4);
		//System.out.println(fries);
		
		Order daniel = new Order("Daniel", "251");
		//daniel.addItem(fries);
		daniel.addItem(burgers);
		//System.out.print(daniel);
		
		DiningHall hall = new DiningHall("251");
		hall.addMenuItem(new Side("fries", 4));
		hall.addMenuItem(new Entree("burgers", 8));
		System.out.println(hall.findItem("burgers"));
		System.out.println(hall.placeOrder(daniel));
		System.out.println(hall);
	}
}

