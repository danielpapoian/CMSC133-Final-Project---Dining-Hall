package tests;
import dining.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PublicTests {

    @Test
    public void testLoadMenu() {
        OrderSystem system = new OrderSystem();
        assertTrue(system.loadMenu("data/menu.txt"));
    }

    @Test
    public void testPlaceOrder() {
        OrderSystem system = new OrderSystem();
        system.loadMenu("data/menu.txt");

        DiningHall hall = system.findHall("251 North");
        Order order = new Order("Student", "251 North");

        order.addItem(hall.findItem("Smashburger"));
        order.addItem(hall.findItem("Fries"));

        assertEquals(14, system.placeOrder(order));
    }

    @Test
    public void testRecursiveTotal() {
        Order order = new Order("Student", "251 North");

        order.addItem(new Entree("Smashburger", 8));
        order.addItem(new Side("Fries", 4));

        assertEquals(14, order.totalPrepTime(0));
    }
}