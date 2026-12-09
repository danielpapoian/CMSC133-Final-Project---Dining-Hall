package dining;

public class Side extends MenuItem {
	//The side subclass, similar to entree, but no getter for order time, as it doesn't change 
	public Side(String name, int prepTime) {
		super(name, prepTime);
	}
	public String toString() {
		return "Side: " + super.toString();
	}
}
