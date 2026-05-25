import java.io.IOException;
import java.util.Arrays;
/**
 * Demonstrates the RegistrationMethods class by reading car owner
 * registration data from a text file, storing it in an array, and
 * printing reports for all owners, overdue registrations, and
 * registrations expiring within three months.
 *
 * @author Lorence Sacco-Salerno
 * @version v11.04.01.26
 * @since May 25, 2026
 */
public class RegDemo
{
    public static void main(String[ ] args) throws IOException{
        int size; //set to return of getArraySize()
        RegistrationMethods dmv = new RegistrationMethods(); 
        dmv.setFileNames();
        size = dmv.getArraySize(); 
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState); 
        dmv.printArrayToFile ("List of Car Owners",ltState);
        CarOwner[] overDue =  dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration",overDue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three month or less",almostDue);
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}