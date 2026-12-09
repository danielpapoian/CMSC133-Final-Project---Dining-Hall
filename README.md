Debugging: 
MenuItem.java: I had this. on the right side instead of the left side in my constructor
Side.java: I initialized name and prepTime here again, when MenuItem already creates these instance fields. I caught this when making the fries side object in main. When I was writing my DiningHall class, in the findItem method,
I called menu.get(i).equals(itemName), missing .getName(), which automatically returned false as it was searching through menu items for strings, instead of searching through strings. 
When making tests in main, I noticed no matter what the method would go to the false case, so I double checked everything, and saw that I missed this.

Note for professor (Use of AI): I was unsure whether having two identical subclasses, Entree and Side, would satisfy the inheritance requirement, not just the superclass/subclass requirement.
I ran the idea of having one or both of the classes have a different preptime by generative AI, since this would use an override and since logically entrees take longer than sides to make,
and it essentially told me this: By adding preptime to entree, MenuItem returns the base prep time, side inherits it, and entree overrides it, which would make the PrepTime interface useful, and show polymorphism+meaningful inheritance.
I agreed with it's logic and the decision to add time for entree, however all coding and debugging was done by me.