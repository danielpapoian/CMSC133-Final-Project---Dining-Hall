package dining;

//The entree subclass, each order here takes 2 more minutes to prepare than normal
public class Entree extends MenuItem {
	// creates an entree
	public Entree(String name, int prepTime) {
		super(name, prepTime);
	}

	// adds 2 minutes of cooking time
	public int getPrepTime() {
		return super.getPrepTime() + 2;
	}

	// labels the item as an entree
	public String toString() {
		return "Entree: " + super.toString();
	}
}
