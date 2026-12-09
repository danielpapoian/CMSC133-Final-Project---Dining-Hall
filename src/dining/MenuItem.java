package dining;
//main menu class, implements the preptime interface, creates a constructor, name+preptime instance variables, a getter for preptime and name, and a toString
public class MenuItem implements PrepTime {
	private String name;
	private int prepTime;
	public MenuItem(String name, int prepTime) {
		//for debugging: i had 'this.' on the right side instead of the left side at first
		this.name = name;
		this.prepTime = prepTime;
	}
	public int getPrepTime() {
		return this.prepTime;
	}
	public String getName() {
		return this.name;
	}
	public String toString() {
		return this.getName() + " (" + this.getPrepTime() + " min)"; 
	}
}
