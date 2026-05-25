import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 
 * This class contains the methods used to
 * process vehicle registration information.
 * It handles file input/output, array processing,
 * and registration expiration calculations
 * for the Looney Tunes DMV system.
 * 
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 5/24/2026 (Amelia Durand, v4.2)
 * @version v4.2
 * 
 */
public class RegistrationMethods {
    private String inputFileName;
    private String outputFileName;

    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * Prompts the user for the input and output file paths.
     */
    public void setFileNames() {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        String inPath = keyboard.nextLine();

        File inputFile = new File(inPath);
        while (!inputFile.exists()) {
            System.out.print("File not found. Enter a valid path to the registrations.csv file: ");
            inPath = keyboard.nextLine();
            inputFile = new File(inPath);
        }
        inputFileName = inPath;

        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();

        File outFile = new File(outputFileName);
        File parent = outFile.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
    }

    /**
     * Counts the number of data lines in the input file.
     *
     * @return the number of records in the file
     */
    public int getArraySize() {
        int count = 0;

        try (Scanner input = new Scanner(new File(inputFileName))) {
            if (input.hasNextLine()) {
                input.nextLine(); // skip header
            }

            while (input.hasNextLine()) {
                input.nextLine();
                count++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return count;
    }

    /**
     * Reads the csv file and stores the records into the array.
     *
     * @param inArray the array to fill
     */
    public void processTextToArray(CarOwner[] inArray) {

    try (Scanner input = new Scanner(new File(inputFileName))) {

        // skip header
        if (input.hasNextLine()) {
            input.nextLine();
        }

        int element = 0;

        while (input.hasNextLine() && element < inArray.length) {

            String line = input.nextLine();

            System.out.println("LINE = " + line);

            String[] parts = line.split(",");

            System.out.println("PARTS LENGTH = " + parts.length);

            if (parts.length >= 5) {

                String last = parts[0].trim();
                String first = parts[1].trim();
                String license = parts[2].trim();
                int month = Integer.parseInt(parts[3].trim());
                int year = Integer.parseInt(parts[4].trim());

                inArray[element] =
                    new CarOwner(first, last, license, month, year);

                element++;
            }
        }

    } catch (IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }
}
    /**
     * Writes a header and the array contents to the output file.
     *
     * @param inMsg  the section header
     * @param inArray the array to print
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) {
        try (PrintWriter output = new PrintWriter(new FileWriter(outputFileName, true))) {
            output.println(inMsg);

            for (CarOwner owner : inArray) {
                if (owner != null) {
                    output.println(owner);
                }
            }

            output.println();
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    /**
     * Returns an array of owners whose registrations are over 12 months old.
     *
     * @param inArray the source array
     * @return the overdue owners
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int totalMonths = (REG_YEAR * 12) + REG_MONTH;
        int count = 0;

        for (CarOwner owner : inArray) {
            if (owner != null) {
                int regMonths = (owner.getYear() * 12) + owner.getMonth();
                if (totalMonths - regMonths > 12) {
                    count++;
                }
            }
        }

        CarOwner[] overdue = new CarOwner[count];
        int index = 0;

        for (CarOwner owner : inArray) {
            if (owner != null) {
                int regMonths = (owner.getYear() * 12) + owner.getMonth();
                if (totalMonths - regMonths > 12) {
                    overdue[index] = owner;
                    index++;
                }
            }
        }

        return overdue;
    }

    /**
     * Returns an array of owners whose registrations expire in 3 months or less.
     *
     * @param inArray the source array
     * @return the almost due owners
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int totalMonths = (REG_YEAR * 12) + REG_MONTH;
        int count = 0;

        for (CarOwner owner : inArray) {
            if (owner != null) {
                int regMonths = (owner.getYear() * 12) + owner.getMonth();
                int diff = totalMonths - regMonths;
                if (diff > 9 && diff <= 12) {
                    count++;
                }
            }
        }

        CarOwner[] almostDue = new CarOwner[count];
        int index = 0;

        for (CarOwner owner : inArray) {
            if (owner != null) {
                int regMonths = (owner.getYear() * 12) + owner.getMonth();
                int diff = totalMonths - regMonths;
                if (diff > 9 && diff <= 12) {
                    almostDue[index] = owner;
                    index++;
                }
            }
        }

        return almostDue;
    }

    /**
     * Returns the output file path.
     *
     * @return the output file path
     */
    public String getOutputFileName() {
        return outputFileName;
    }
}