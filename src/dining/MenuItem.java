package dining;

//dining hall menu class
public class MenuItem implements PrepTime {
	private String name;
	private int prepTime;

	// creates a menu item with a name and prep time
	public MenuItem(String name, int prepTime) {
		this.name = name;
		this.prepTime = prepTime;
	}

	// returns the base prep time
	public int getPrepTime() {
		return this.prepTime;
	}

	// returns the item's name
	public String getName() {
		return this.name;
	}

	// returns the name and prep time
	public String toString() {
		return this.getName() + " (" + this.getPrepTime() + " min)";
	}
}
