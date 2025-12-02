/*
 * Class: CMSC203 CRN 20813
 * Instructor: Ahmed Tarek
 * Description: Represents a Management Company that manages a list of properties.
 * Due: 10/29/2025
 * Platform/compiler: Eclipse/JVM
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Yonatan Rubin
 */

public class ManagementCompany {
	private String name;
	private String taxID;
	private double mgmtFee;
	private Property[] properties;
	private Plot plot;
	private int numberOfProperties;

	// Constants
	public static final int MAX_PROPERTY = 5;
	public static final int MGMT_WIDTH = 10;
	public static final int MGMT_DEPTH = 10;

	/**
	 * No-Arg Constructor
	 */
	public ManagementCompany() {
		this("", "", 0);
	}

	/**
	 * Parameterized Constructor
	 */
	public ManagementCompany(String name, String taxID, double mgmtFee) {
		this.name = name;
		this.taxID = taxID;
		this.mgmtFee = mgmtFee;
		this.plot = new Plot(0, 0, MGMT_WIDTH, MGMT_DEPTH);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}

	/**
	 * Parameterized Constructor with specific Plot
	 */
	public ManagementCompany(String name, String taxID, double mgmtFee, int x, int y, int width, int depth) {
		this.name = name;
		this.taxID = taxID;
		this.mgmtFee = mgmtFee;
		this.plot = new Plot(x, y, width, depth);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}

	/**
	 * Copy Constructor
	 */
	public ManagementCompany(ManagementCompany otherCompany) {
		this.name = otherCompany.name;
		this.taxID = otherCompany.taxID;
		this.mgmtFee = otherCompany.mgmtFee;
		this.plot = new Plot(otherCompany.plot);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = otherCompany.numberOfProperties;

		for (int i = 0; i < otherCompany.numberOfProperties; i++) {
			if (otherCompany.properties[i] != null) {
				this.properties[i] = new Property(otherCompany.properties[i]);
			}
		}
	}

	/**
	 * Adds a property to the management company.
	 */
	public int addProperty(Property property) {
		// Return codes: -1 full, -2 null, -3 not encompassed, -4 overlaps
		if (numberOfProperties >= MAX_PROPERTY)
			return -1;
		if (property == null)
			return -2;
		if (!this.plot.encompasses(property.getPlot()))
			return -3;

		for (int i = 0; i < numberOfProperties; i++) {
			if (properties[i].getPlot().overlaps(property.getPlot())) {
				return -4;
			}
		}

		// Successful add
		properties[numberOfProperties] = new Property(property);
		numberOfProperties++;
		return numberOfProperties - 1;
	}

	public int addProperty(String name, String city, double rent, String owner) {
		return addProperty(new Property(name, city, rent, owner));
	}

	public int addProperty(String name, String city, double rent, String owner, int x, int y, int width, int depth) {
		return addProperty(new Property(name, city, rent, owner, x, y, width, depth));
	}

	public double getTotalRent() {
		double total = 0;
		for (int i = 0; i < numberOfProperties; i++) {
			total += properties[i].getRentAmount();
		}
		return total;
	}

	/**
	 * Returns the property with the highest rent.
	 */
	public Property getHighestRentProperty() {
		if (numberOfProperties == 0)
			return null;
		Property maxProp = properties[0];
		for (int i = 1; i < numberOfProperties; i++) {
			if (properties[i].getRentAmount() > maxProp.getRentAmount()) {
				maxProp = properties[i];
			}
		}
		return maxProp;
	}

	public void removeLastProperty() {
		if (numberOfProperties > 0) {
			properties[numberOfProperties - 1] = null;
			numberOfProperties--;
		}
	}

	public boolean isPropertiesFull() {
		return numberOfProperties >= MAX_PROPERTY;
	}

	public int getPropertiesCount() {
		return numberOfProperties;
	}

	public boolean isManagementFeeValid() {
		return mgmtFee >= 0 && mgmtFee <= 100;
	}

	public String getName() {
		return name;
	}

	public String getTaxID() {
		return taxID;
	}

	public double getMgmtFee() {
		return mgmtFee;
	}

	public Plot getPlot() {
		return plot;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("List of the properties for ").append(name).append(", taxID: ").append(taxID).append("\n");
		sb.append("______________________________________________________\n");
		for (int i = 0; i < numberOfProperties; i++) {
			sb.append(properties[i].toString()).append("\n");
		}
		sb.append("______________________________________________________\n");

		double totalFee = getTotalRent() * (mgmtFee / 100);
		sb.append("\n");
		sb.append("total management Fee: ").append(String.format("%.1f", totalFee)); // Matches example output format

		return sb.toString();
	}
}