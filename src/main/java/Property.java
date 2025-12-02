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

public class Property {
	private String propertyName;
	private String city;
	private double rentAmount;
	private String owner;
	private Plot plot;

	/**
	 * No-arg Constructor, creates a new object with empty strings and a default
	 * Plot
	 */
	public Property() {
		this("", "", 0.0, "");
	}

	/**
	 * Copy Constructor
	 * 
	 * @param p The property object to copy
	 */
	public Property(Property p) {
		this(p.propertyName, p.city, p.rentAmount, p.owner);
		this.plot = new Plot(p.plot); // Deep copy of the plot
	}

	/**
	 * Parameterized Constructor without Plot information (creates default Plot)
	 * 
	 * @param propertyName Property Name
	 * @param city         City
	 * @param rentAmount   Rent Amount
	 * @param owner        Owner Name
	 */
	public Property(String propertyName, String city, double rentAmount, String owner) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot();
	}

	/**
	 * Parameterized Constructor with Plot information
	 * 
	 * @param propertyName Property Name
	 * @param city         City
	 * @param rentAmount   Rent Amount
	 * @param owner        Owner Name
	 * @param x            Plot x
	 * @param y            Plot y
	 * @param width        Plot width
	 * @param depth        Plot depth
	 */
	public Property(String propertyName, String city, double rentAmount, String owner, int x, int y, int width,
			int depth) {
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot(x, y, width, depth);
	}

	// Getters and Setters
	public String getPropertyName() {
		return propertyName;
	}

	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public double getRentAmount() {
		return rentAmount;
	}

	public void setRentAmount(double rentAmount) {
		this.rentAmount = rentAmount;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public Plot getPlot() {
		return plot;
	}

	/**
	 * Sets the plot.
	 * 
	 * @param x
	 * @param y
	 * @param width
	 * @param depth Note: Typically a setter for the Plot object itself might be
	 *              expected, but this allows setting dimensions directly if needed.
	 */
	public void setPlot(int x, int y, int width, int depth) {
		this.plot = new Plot(x, y, width, depth);
	}

	/**
	 * Returns the string representation of the property. Format:
	 * propertyName,city,owner,rentAmount (no spaces)
	 * 
	 * @return String representation
	 */
	@Override
	public String toString() {
		// Format: [property name],[ city],[ owner],[ rental amount]
		return propertyName + "," + city + "," + owner + "," + rentAmount;
	}
}