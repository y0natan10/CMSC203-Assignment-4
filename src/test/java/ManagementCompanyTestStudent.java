/*
 * Class: CMSC203 CRN 20813
 * Instructor: Ahmed Tarek
 * Description: JUnit tests for the ManagementCompany class.
 * Due: 10/29/2025
 * Platform/compiler: Eclipse/JVM
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Yonatan Rubin
 */

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class ManagementCompanyTestStudent {
	ManagementCompany mgmt;

	@Before
	public void setUp() throws Exception {
		// Create a company with a standard 10x10 plot at 0,0
		mgmt = new ManagementCompany("TestCompany", "12345", 10.0);
	}

	@After
	public void tearDown() throws Exception {
		mgmt = null;
	}

	@Test
	public void testAddProperty() {
		// Test 1: Successful add (Index 0)
		Property p1 = new Property("P1", "City", 1000, "Owner", 0, 0, 2, 2);
		assertEquals(0, mgmt.addProperty(p1));

		// Test 2: Successful add (Index 1)
		Property p2 = new Property("P2", "City", 1000, "Owner", 3, 0, 2, 2);
		assertEquals(1, mgmt.addProperty(p2));

		// Test 3: Overlap (-4)
		Property pOverlap = new Property("Overlap", "City", 1000, "Owner", 1, 1, 2, 2); // Overlaps p1
		assertEquals(-4, mgmt.addProperty(pOverlap));

		// Test 4: Not Encompassed (-3)
		Property pOutside = new Property("Outside", "City", 1000, "Owner", 12, 12, 2, 2); // Outside 10x10
		assertEquals(-3, mgmt.addProperty(pOutside));

		// Test 5: Null (-2)
		assertEquals(-2, mgmt.addProperty(null));

		// Fill remaining spots to test Full (-1)
		mgmt.addProperty(new Property("P3", "City", 1000, "Owner", 6, 0, 2, 2));
		mgmt.addProperty(new Property("P4", "City", 1000, "Owner", 0, 3, 2, 2));
		mgmt.addProperty(new Property("P5", "City", 1000, "Owner", 3, 3, 2, 2)); // Array is now full (5 items)

		Property pFull = new Property("Full", "City", 1000, "Owner", 6, 3, 2, 2);
		assertEquals(-1, mgmt.addProperty(pFull));
	}

	@Test
	public void testGetTotalRent() {
		mgmt.addProperty("P1", "City", 1000, "Owner");
		mgmt.addProperty("P2", "City", 2000, "Owner", 2, 2, 2, 2);
		assertEquals(3000.0, mgmt.getTotalRent(), 0.01);
	}

	@Test
	public void testGetHighestRentPropperty() {
		mgmt.addProperty("Cheap", "City", 500, "Owner");
		mgmt.addProperty("Expensive", "City", 5000, "Owner", 2, 2, 2, 2);
		mgmt.addProperty("Mid", "City", 1500, "Owner", 5, 5, 2, 2);

		assertEquals(5000.0, mgmt.getHighestRentProperty().getRentAmount(), 0.01);
	}

	@Test
	public void testRemoveLastProperty() {
		mgmt.addProperty("P1", "City", 1000, "Owner");
		assertEquals(1, mgmt.getPropertiesCount());
		mgmt.removeLastProperty();
		assertEquals(0, mgmt.getPropertiesCount());
	}

	@Test
	public void testIsPropertiesFull() {
		assertFalse(mgmt.isPropertiesFull());
		mgmt.addProperty("P1", "City", 1000, "Owner", 0, 0, 1, 1);
		mgmt.addProperty("P2", "City", 1000, "Owner", 1, 0, 1, 1);
		mgmt.addProperty("P3", "City", 1000, "Owner", 2, 0, 1, 1);
		mgmt.addProperty("P4", "City", 1000, "Owner", 3, 0, 1, 1);
		mgmt.addProperty("P5", "City", 1000, "Owner", 4, 0, 1, 1);
		assertTrue(mgmt.isPropertiesFull());
	}

	@Test
	public void testToString() {
		mgmt.addProperty("P1", "City", 1000, "Owner", 0, 0, 1, 1);
		String str = mgmt.toString();
		assertTrue(str.contains("TestCompany"));
		assertTrue(str.contains("12345"));
		assertTrue(str.contains("P1"));
	}
}