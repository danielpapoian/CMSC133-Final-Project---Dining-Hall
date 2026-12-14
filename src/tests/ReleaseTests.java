package tests;

import dining.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ReleaseTests {

    @Test
    public void testMissingFile() {
        OrderSystem system = new OrderSystem();
        assertFalse(system.loadMenu("data/cmsc.txt"));
    }

    @Test
    public void testEmptyOrder() {
        OrderSystem system = new OrderSystem();
        system.loadMenu("data/menu.txt");

        Order order = new Order("Student", "251 North");

        assertEquals(0, order.totalPrepTime(0));
        assertEquals(0, system.placeOrder(order));
    }

    @Test
    public void testSingleItem() {
        Order order = new Order("Student", "251 North");
        order.addItem(new Side("Fries", 4));

        assertEquals(4, order.totalPrepTime(0));
    }

    @Test
    public void testRepeatedItems() {
        Order order = new Order("Student", "251 North");

        order.addItem(new Side("Fries", 4));
        order.addItem(new Side("Fries", 4));

        assertEquals(8, order.totalPrepTime(0));
    }

    @Test
    public void testInvalidHall() {
        OrderSystem system = new OrderSystem();
        system.loadMenu("data/menu.txt");

        Order order = new Order("Student", "");
        order.addItem(new Side("Fries", 4));

        assertEquals(0, system.placeOrder(order));
    }

    @Test
    public void testSearches() {
        OrderSystem system = new OrderSystem();
        system.loadMenu("data/menu.txt");

        DiningHall hall = system.findHall("251 North");

        assertNull(system.findHall("None"));
        assertNull(hall.findItem("Fork"));
        assertEquals("Fries", hall.findItem("Fries").getName());
    }
}