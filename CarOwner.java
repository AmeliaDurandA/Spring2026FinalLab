/**
 * 
 * This class represents a CarOwner object that
 * extends the Citizen class.
 * A CarOwner contains vehicle registration
 * information including license number,
 * registration month, and registration year.
 * 
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 5/24/2026 (Amelia Durand, v2.0)
 * @version v2.0
 * 
 */
public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;

    /**
     * Creates a car owner with default values.
     */
    public CarOwner() {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Creates a car owner with the given values.
     *
     * @param inFirst   the first name
     * @param inLast    the last name
     * @param inLicense the license number
     * @param inMonth   the registration month
     * @param inYear    the registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear) {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the license number.
     *
     * @param inLicense the license number
     */
    public void setLicense(String inLicense) {
        license = inLicense;
    }

    /**
     * Returns the license number.
     *
     * @return the license number
     */
    public String getLicense() {
        return license;
    }

    /**
     * Sets the registration month.
     *
     * @param inMonth the registration month
     */
    public void setmonth(int inMonth) {
        month = inMonth;
    }

    /**
     * Returns the registration month.
     *
     * @return the registration month
     */
    public int getMonth() {
        return month;
    }

    /**
     * Sets the registration year.
     *
     * @param inYear the registration year
     */
    public void setYear(int inYear) {
        year = inYear;
    }

    /**
     * Returns the registration year.
     *
     * @return the registration year
     */
    public int getYear() {
        return year;
    }

    /**
     * Returns the formatted car owner information.
     *
     * @return formatted owner data
     */
    @Override
    public String toString() {
        return super.toString() + " " + license + " " + month + "/" + year;
    }
}