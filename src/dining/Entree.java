package dining;

public class Entree extends MenuItem {
	//The entree subclass, each order here takes 2 more minutes to prepare than normal
	public Entree(String name, int prepTime) {
		super(name, prepTime);
	}
	public int getPrepTime() {
		return super.getPrepTime() + 2;
	}
	public String toString() {
		return "Entree: " + super.toString();
	}
}
