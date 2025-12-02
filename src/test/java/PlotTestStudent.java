/*
 * Class: CMSC203 CRN 20813
 * Instructor: Ahmed Tarek
 * Description: JUnit tests for the Plot class.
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

public class PlotTestStudent {
	private Plot plot1, plot2, plot3;

	@Before
	public void setUp() throws Exception {
		plot1 = new Plot(1, 1, 5, 5);
		plot2 = new Plot(2, 2, 2, 2); // Inside plot1
		plot3 = new Plot(6, 6, 2, 2); // Outside plot1
	}

	@After
	public void tearDown() throws Exception {
		plot1 = plot2 = plot3 = null;
	}

	@Test
	public void testOverlaps() {
		assertTrue(plot1.overlaps(plot2));
		assertFalse(plot1.overlaps(plot3));
		// Test edge case
		Plot edgePlot = new Plot(6, 1, 2, 2); // Shares edge with plot1 at x=6
		assertFalse(plot1.overlaps(edgePlot)); // Touching edges should not count as overlap
	}

	@Test
	public void testEncompasses() {
		assertTrue(plot1.encompasses(plot2));
		assertFalse(plot1.encompasses(plot3));
		assertFalse(plot2.encompasses(plot1));
	}

	@Test
	public void testToString() {
		assertEquals("1,1,5,5", plot1.toString());
		assertEquals("2,2,2,2", plot2.toString());
	}

	@Test
	public void testGetters() {
		assertEquals(1, plot1.getX());
		assertEquals(1, plot1.getY());
		assertEquals(5, plot1.getWidth());
		assertEquals(5, plot1.getDepth());
	}

	@Test
	public void testSetters() {
		plot1.setX(10);
		plot1.setY(10);
		plot1.setWidth(20);
		plot1.setDepth(20);
		assertEquals(10, plot1.getX());
		assertEquals(10, plot1.getY());
		assertEquals(20, plot1.getWidth());
		assertEquals(20, plot1.getDepth());
	}

	@Test
	public void testConstructors() {
		Plot p = new Plot();
		assertEquals(0, p.getX());
		assertEquals(0, p.getY());
		assertEquals(1, p.getWidth());
		assertEquals(1, p.getDepth());

		Plot pCopy = new Plot(plot1);
		assertEquals(plot1.getX(), pCopy.getX());
		assertEquals(plot1.getY(), pCopy.getY());
	}
}