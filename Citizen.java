/**
 * 
 * This class represents a Citizen object with
 * a first name and last name.
 * It serves as the superclass for the CarOwner class.
 * 
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 5/24/2026 (Amelia Durand, v2.5.3)
 * @version v2.5.3
 * 
 */
public class Citizen {
    private String firstName;
    private String lastName;

    /**
     * Creates a citizen with default values.
     */
    public Citizen() {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Creates a citizen with the given first and last name.
     *
     * @param inFirst the first name
     * @param inLast  the last name
     */
    public Citizen(String inFirst, String inLast) {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the first name.
     *
     * @param inFirst the first name
     */
    public void setFirstName(String inFirst) {
        firstName = inFirst;
    }

    /**
     * Returns the first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the last name.
     *
     * @param inLast the last name
     */
    public void setLastName(String inLast) {
        lastName = inLast;
    }

    /**
     * Returns the last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns the citizen's full name.
     *
     * @return first name, a space, and last name
     */
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}