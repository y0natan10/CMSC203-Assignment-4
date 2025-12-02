/*
 * Class: CMSC203 CRN 20813
 * Instructor: Ahmed Tarek
 * Description: Represents a Plot with x, y coordinates and width, depth dimensions.
 * Includes logic for overlap and encompass checks.
 * Due: 10/29/2025
 * Platform/compiler: Eclipse/JVM
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Yonatan Rubin
 */

public class Plot {
	private int x;
	private int y;
	private int width;
	private int depth;

	/**
	 * No-arg Constructor, creates a default Plot with x=0, y=0, width=1, depth=1
	 */
	public Plot() {
		this(0, 0, 1, 1);
	}

	/**
	 * Parameterized Constructor
	 * 
	 * @param x     The x-coordinate of the upper left corner
	 * @param y     The y-coordinate of the upper left corner
	 * @param width The width of the plot
	 * @param depth The depth of the plot
	 */
	public Plot(int x, int y, int width, int depth) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.depth = depth;
	}

	/**
	 * Copy Constructor
	 * 
	 * @param p The plot to copy
	 */
	public Plot(Plot p) {
		this(p.x, p.y, p.width, p.depth);
	}

	/**
	 * Determines if this plot overlaps the parameter plot.
	 * 
	 * @param plot The plot to check against
	 * @return true if the two plots overlap, false otherwise
	 */
	public boolean overlaps(Plot plot) {
		// Logic based on standard rectangle intersection
		// If one rectangle is to the left of the other
		if (this.x + this.width <= plot.x || plot.x + plot.width <= this.x) {
			return false;
		}
		// If one rectangle is above the other
		if (this.y + this.depth <= plot.y || plot.y + plot.depth <= this.y) {
			return false;
		}
		return true;
	}

	/**
	 * Determines if this plot encompasses (contains) the parameter plot.
	 * 
	 * @param plot The plot to check against
	 * @return true if this plot contains the parameter plot, inclusive of edges
	 */
	public boolean encompasses(Plot plot) {
		// Inclusive determination
		boolean xFits = (plot.x >= this.x) && ((plot.x + plot.width) <= (this.x + this.width));
		boolean yFits = (plot.y >= this.y) && ((plot.y + plot.depth) <= (this.y + this.depth));
		return xFits && yFits;
	}

	// Getters and Setters
	public void setX(int x) {
		this.x = x;
	}

	public int getX() {
		return x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getY() {
		return y;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getWidth() {
		return width;
	}

	public void setDepth(int depth) {
		this.depth = depth;
	}

	public int getDepth() {
		return depth;
	}

	/**
	 * Returns the string representation of the plot. Format: x,y,width,depth (no
	 * spaces)
	 * 
	 * @return String representation
	 */
	@Override
	public String toString() {
		// Format: [x],[y],[width],[depth]
		return x + "," + y + "," + width + "," + depth;
	}
}