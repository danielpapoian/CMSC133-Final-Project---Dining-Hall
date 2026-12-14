package dining;

//a side (or can be a drink) that uses the base prep time
public class Side extends MenuItem {
	// creates a side
	public Side(String name, int prepTime) {
		super(name, prepTime);
	}

	// labels the item as a side
	public String toString() {
		return "Side: " + super.toString();
	}
}
