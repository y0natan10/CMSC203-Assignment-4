/*
 * Class: CMSC203 CRN 20813
 * Instructor: Ahmed Tarek
 * Description: JUnit tests for the Property class.
 * Due: 10/29/2025
 * Platform/compiler: Eclipse/JVM
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Yonatan Rubin
 */

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PropertyTestStudent {
	Property prop1;

	@Before
	public void setUp() throws Exception {
		prop1 = new Property("MyProperty", "Rockville", 2500.00, "Yonatan");
	}

	@After
	public void tearDown() throws Exception {
		prop1 = null;
	}

	@Test
	public void testGetPropertyName() {
		assertEquals("MyProperty", prop1.getPropertyName());
	}

	@Test
	public void testGetRentAmount() {
		assertEquals(2500.00, prop1.getRentAmount(), 0.01);
	}

	@Test
	public void testGetPlot() {
		assertNotNull(prop1.getPlot());
		// Default plot values if not specified
		assertEquals(0, prop1.getPlot().getX());
		assertEquals(0, prop1.getPlot().getY());
	}

	@Test
	public void testToString() {
		// [cite: 46] Format: [property name],[ city],[ owner],[ rental amount]
		assertEquals("MyProperty,Rockville,Yonatan,2500.0", prop1.toString());
	}

	@Test
	public void testSetters() {
		prop1.setCity("Silver Spring");
		assertEquals("Silver Spring", prop1.getCity());
		prop1.setOwner("Bank");
		assertEquals("Bank", prop1.getOwner());
	}

	@Test
	public void testConstructors() {
		Property p = new Property();
		assertEquals("", p.getPropertyName());

		Property p2 = new Property("Name", "City", 100, "Owner", 1, 1, 2, 2);
		assertEquals(1, p2.getPlot().getX());
		assertEquals(2, p2.getPlot().getWidth());

		Property pCopy = new Property(prop1);
		assertEquals("MyProperty", pCopy.getPropertyName());
	}
}