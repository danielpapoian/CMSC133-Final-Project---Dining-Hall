Debugging: 
MenuItem.java: I had this. on the right side instead of the left side in my constructor
Side.java: I initialized name and prepTime here again, when MenuItem already creates these instance fields. I caught this when making the fries side object in main. When I was writing my DiningHall class, in the findItem method,
I called menu.get(i).equals(itemName), missing .getName(), which automatically returned false as it was searching through menu items for strings, instead of searching through strings. 
When making tests in main, I noticed no matter what the method would go to the false case, so I double checked everything, and saw that I missed this.

Note for professor (Use of AI): I was unsure whether having two identical subclasses, Entree and Side, would satisfy the inheritance requirement, not just the superclass/subclass requirement.
I ran the idea of having one or both of the classes have a different preptime by generative AI, since this would use an override and since logically entrees take longer than sides to make,
and it essentially told me this: By adding preptime to entree, MenuItem returns the base prep time, side inherits it, and entree overrides it, which would make the PrepTime interface useful, and show polymorphism+meaningful inheritance.
I agreed with it's logic and the decision to add time for entree, however all coding and debugging was done by me.

Test Plan:

Public:
1. Load menu - Input: data/menu.txt - Expected Output: true - Actual Output: true
2. Place order - Input: Smashburger + Fries - Expected Output: 14 minutes - Actual Output: 14 minutes
3. Recursive total - Input: Smashburger + Fries - Expected Output: 14 minutes - Actual Output: 14 minutes

Release:
1. Missing file - Input: data/cmsc.txt - Expected Output: false - Actual Output: false
2. Empty order - Input: No items - Expected Output: 0 minutes - Actual Output: 0 minutes
3. Single item order - Input: Fries - Expected Output: 4 minutes - Actual Output: 4 minutes
4. Repeated items - Input: Fries + Fries - Expected Output: 8 minutes - Actual Output: 8 minutes
5. Order at invalid hall - Input: Hall "", Fries - Expected Output: 0 - Actual Output: 0
6. Item and hall searches - Input: findHall("None"), findItem("Fork"), findItem("Fries") - Expected Output: null, null, Fries - Actual Output: null, null, Fries