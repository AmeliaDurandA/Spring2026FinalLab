/**
 * 
 * This driver class tests the registration
 * tracking system for the State of Looney Tunes.
 * It creates RegistrationMethods objects,
 * processes registration records, and
 * generates the output report file.
 * 
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 5/24/2026 (Amelia Durand, v1.7)
 * @version v1.7
 * 
 */
public class RegistrationDemo {
    /**
     * Main method.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        RegistrationMethods dmv = new RegistrationMethods();

        dmv.setFileNames();

        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];

        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}