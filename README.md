OVERVIEW:

My project is a program that allows UMD students to order food ahead of time from any of the three dining halls (Yahentamitsi, South Campus, and 251 North).
The program reads the menus from a text file, asks the student which dining hall they want to order from, lets them choose items, and calculates how long their order will take to prepare.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

(EXPLANATION VIDEO LINK): Unlisted YouTube Video: https://youtu.be/92xGVYXeQVg
I didn't include a demonstration of running the program, but it's really simple, you just run main and follow the prompts - Enter your name, enter a dining hall, choose the food you want, and enter "Done"

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

HOW TO RUN:

Import the project into Eclipse.
Make sure data/menu.txt is in the project folder.
Run Main.java and follow the instructions in the console.
To run the tests, run PublicTests.java and ReleaseTests.java

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

CLASSES:

PrepTime.java - Interface that contains the getPrepTime method.
MenuItem.java - Superclass that stores the name and prep time of a menu item.
Entree.java - Extends MenuItem and adds 2 minutes to the prep time.
Side.java - Extends MenuItem and uses the original prep time.
Order.java - Stores the student's order and recursively calculates the total prep time.
DiningHall.java - Stores the menu for a dining hall, searches for items, and places orders.
OrderSystem.java - Reads the menu text file and manages the dining halls.
Main.java - Takes user input and runs the program.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

FEATURES:

Reads and displays the menus for all three dining halls.
Allows the student to choose a dining hall and order as many items as they want until they type "Done".
Handles invalid dining halls, invalid menu items, and empty orders.
Recursively calculates the total prep time of an order, with entrees taking 2 extra minutes to prepare.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

PROPOSAL:

Inspired by the good food they’ve been serving us recently, I want to make my project a menu/ordering ‘app’ for the main 3 dining halls here on campus. 
It’ll have the menus for each dining hall and let students order ahead from the different varieties of food from Yahentamitsi, South, and 251 North, and I’ll add an estimated pickup time as well. 
To cover the text input/output requirement, I’ll make a text file (probably a csv) of the hall, one the food options of the specific hall, and the estimated time to make the food for each row. 
I plan on doing a Menu superclass with entree + sides subclasses, an interface to make a getter for prep times, and a main class for student orders and all necessary info. 
(Note on recursion, from canvas feedback:) For recursion, each order will add up its total prep time with a recursive method that adds the first item's prep time to the total of the remaining items, stopping once there are no items left.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

CHALLENGES:

As I'll show in my demo video, making the chart and plan on paper was one of the hardest parts, getting started and battling procrastination with such an abstract project was tough. 
Coming up with enough classes and ideas to satisfy all the requirements we were given was also challenging. Having 9 classes, 4 completely independent from each other and the other ones, was definitely confusing,
and I had to go back to my original plan that I drew out dozens of times in order to remember which class did what, which class has an ArrayList of which class, what is main going to call eventually, etc...
Coming up with and writing the tests took a lot of work and a lot of inspiration from past projects, as can be seen in the commit history, I spent the longest on this, because I hadn't previously used assertions myself.
In regards to the tests, when I was creating the 'Junit test case', when building path, the version of Junit wasn't something I considered, and apparently the default one that I added was Junit5, which actually is different
from what we used in previous projects and requires different implementation, so I added a note to use of AI for this, as I tried implementing my tests exactly how Junit4 tests were implemented in previous projects, and that failed.
This was a serious challenge, I used the docs for Junit5: https://docs.junit.org/5.2.0/user-guide/ to try to convert as much myself as possible, but some things, specifically the imports, were made with help from generative AI.
From all of the classes I made, everything was very straightforward, all of the methods were pretty simple to think about and write, except for the loadmenu in OrderSystem. For this method, I knew we went over something like this,
so this took a lot of searching, but I found in ArrayListFileCode.zip, that ReadingFriendsInfo.java implemented something similar to this, and I used the same try/catch technique for my loading method, and a while loop to go through each item 
This was the most complicated method in this project, but going through class examples and lecture code made it achievable. Thankfully, I have a solid amount of GitHub experience, so that part was very straightforward.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

TEST PLAN:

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

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

DEBUGGING: 

MenuItem.java: I had this. on the right side instead of the left side in my constructor
Side.java: I initialized name and prepTime here again, when MenuItem already creates these instance fields. I caught this when making the fries side object in main. When I was writing my DiningHall class, in the findItem method,
I called menu.get(i).equals(itemName), missing .getName(), which automatically returned false as it was searching through menu items for strings, instead of searching through strings. 
When making tests in main, I noticed no matter what the method would go to the false case, so I double checked everything, and saw that I missed this.

Debugging in main.java and loadmenu method in ordersystem: .trim(): something I was aware of, but didn't really remember or think I needed for loading the menu or getting user input. In loadmenu, calling 
nextLine() right after nextInt() keeps the space before the item name, so "Orange Chicken" was actually stored as " Orange Chicken", so the user can't get it right. This same problem later happened in main, and that time I knew exactly what was missing.
To diagnose what was wrong when I was trying to fix this problem in loadmenu, I put a print statement to print itemName under the nextLine for itemName, and I saw that items printed with a space where the first character should've been. Then, I knew it was that one 
example we went over in one of the first weeks, and after a little research I put .trim() to solve the problem, and it fixed the issue.

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

(USE OF AI):

Note for professor : I was unsure whether having two identical subclasses, Entree and Side, would satisfy the inheritance requirement, not just the superclass/subclass requirement.
I ran the idea of having one or both of the classes have a different preptime by generative AI, since this would use an override and since logically entrees take longer than sides to make,
and it essentially told me this: By adding preptime to entree, MenuItem returns the base prep time, side inherits it, and entree overrides it, which would make the PrepTime interface useful, and show polymorphism+meaningful inheritance.
I agreed with it's logic and the decision to add time for entree, however all coding and debugging was done by me.

Public and release tests:
I used Junit5 instead of Junit4 without really paying attention to that difference. The issue is, our previous projects used Junit4, so when I wrote my code modeled after previous projects, it didn't work.
I asked generative AI if there was some big detail I was missing, as my syntax didn't look wrong compared to Junit4 at all. I looked at the docs for Junit5 and tried to convert as much as possible myself, and was 
succesful with things like assertTrue and assertEquals, as those are actually very simple to write. However, before running, I sent my code to generative AI, looking for feedback on my conversion, and 
it flagged that my imports were incorrect, so I used what it suggested for both classes: change the imports from org.junit.Assert.* and org.junit.Test to
  org.junit.jupiter.api.Assertions.* and org.junit.jupiter.api.Test. This worked, all of my tests passed, and I committed right after this. 