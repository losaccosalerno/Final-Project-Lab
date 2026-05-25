import java.util.Scanner;
import java.io.*;
/**
 * Processes vehicle registration records stored in a CSV file.
 * This class reads registration data, creates CarOwner objects,
 * stores them in arrays, identifies overdue and almost-due
 * registrations, and writes formatted reports to an output file.
 *
 * @author Lorence Sacco-Salerno
 * @version v11.03.01.26
 * @since May 25, 2026
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;

    public static final int REG_MONTH = 4;
    public static final int REG_YEAR = 2025;

    /**
     * Sets both input and output file names.
     */
    public void setFileNames()
    {
        Scanner keyboard = new Scanner(System.in);
        File file;

        System.out.print("Provide the location of the csv file to be processed (registration.csv): ");
        inputFileName = keyboard.nextLine();

        file = new File(inputFileName);

        while (!file.exists())
        {
            System.out.print("Incorrect location, provide the location of the csv file to be processed (registration.csv): ");
            inputFileName = keyboard.nextLine();
            file = new File(inputFileName);
        }

        System.out.print("Provide the location for the output(/Users/lorencesacco/Desktop/SCHOOL/FinalProjectLab/Output/output.txt): ");
        outputFileName = keyboard.nextLine();
    }

    /**
     * This method returns an integer based on the number of lines in the input file that has data. 
     * The best way to do this is to create a File object with inputFileName and then a Scanner object with the 
     * File object as an argument. You can then create an accumulator and use a while loop based on hasNextLine() 
     * that increments the accumulator. Before the while loop make sure to move the line pointer down to ignore the 
     * header line (ie input.nextLine()). You will also need to have input.nextLine() in the while loop block to 
     * move line to line otherwise you will have an infinite loop. Since working with Scanner with a File object 
     * argument, you will have a checked exception and either need to throws IOException (or optionally set up 
     * try and catch blocks).
     *
     * @return number of records in the file
     * @throws IOException if file cannot be opened
     */
    public int getArraySize() throws IOException
    {
        int counter = 0;
        String line;

        File file = new File(inputFileName);
        Scanner input = new Scanner(file);

        line = input.nextLine(); // consume header

        while (input.hasNextLine())
        {
            line = input.nextLine();
            counter++;
        }

        input.close();
        return counter;
    }

    /**
     * Adds new CarOwner objects to the CarOwner inArray passed in. For each line of the registration.csv file, 
     * a CarOwner object is added to inArray. Then you can use split based on “,” to create a String array. 
     * Once you split and have the components, how can you use these piece parts to create an object for 
     * inArray - think new, what constructor does new call and with what parameters? 
     * You will also need to create an int var (ie element) to put CarOwner objects into inArray elements. 
     * After adding each CarOwner object, you will need to increment element var. Since working with Scanner with a File object 
     * argument, you will have a checked exception and either need to throws IOException (or optionally set 
     * up try and catch blocks).
     *
     * @param inArray array to store CarOwner objects
     * @throws IOException if file cannot be opened
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException
    {
        int index = 0;
        String line;

        File file = new File(inputFileName);
        Scanner input = new Scanner(file);

        line = input.nextLine(); // consume header

        while (input.hasNextLine())
        {
            line = input.nextLine();

            String[] tokens = line.split(",");

            String last = tokens[0];
            String first = tokens[1];
            String license = tokens[2];
            int month = Integer.parseInt(tokens[3]);
            int year = Integer.parseInt(tokens[4]);

            inArray[index] =
                new CarOwner(first, last, license, month, year);

            index++;
        }

        input.close();
    }

    /**
     * PrintsinMsg and inArray to a file. Message Header is the inMsg passed in. HINT – You will need to use
     * FileWriter set to append. Since working with PrintWriter with a FileWriter object argument, you will have 
     * a checked exception and either need to throws IOException (or optionally set up try and catch blocks).
     *
     * @param inMsg message header
     * @param inArray array to print
     * @throws IOException if file cannot be written
     */
    public void printArrayToFile(String inMsg,
                                 CarOwner[] inArray) throws IOException
    {
        FileWriter file = new FileWriter(outputFileName, true);
        PrintWriter outputStream = new PrintWriter(file);

        outputStream.println(inMsg);

        for (CarOwner owner : inArray)
        {
            outputStream.println(owner);
        }

        outputStream.println();
        outputStream.close();
    }

    /**
     * Generates and returns an array for vehicles whose registration have expired. This is defined as
     * registrations that are over 12 months old based on current REG_MONTH and REG_YEAR. HINT - A helpful
     * way to do this method and almostDue is how you completed findAll() in Lab7. Do one pass to get the 
     * number of occurrences. Create an array basedon this size, and do another pass and add applicable 
     * owners to the new array.
     *
     * @param inArray source array
     * @return overdue owners
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int counter = 0;
        int totalMonths = REG_YEAR * 12 + REG_MONTH;

        for (int i = 0; i < inArray.length; i++)
        {
            if (totalMonths -
                (inArray[i].getYear() * 12 +
                 inArray[i].getMonth()) > 12)
            {
                counter++;
            }
        }

        CarOwner[] overDue = new CarOwner[counter];

        int index = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            if (totalMonths -
                (inArray[i].getYear() * 12 +
                 inArray[i].getMonth()) > 12)
            {
                overDue[index] = inArray[i];
                index++;
            }
        }

        return overDue;
    }

    /**
     * Method that generates and returns an array for vehicles whose registration will expire in three 
     * months or less (months 10-12). The state of Looney Tunes sends a reminder three months out to the 
     * car owner.
     *
     * @param inArray source array
     * @return almost-due owners
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int counter = 0;
        int totalMonths = REG_YEAR * 12 + REG_MONTH;

        for (int i = 0; i < inArray.length; i++)
        {
            int difference =
                totalMonths -
                (inArray[i].getYear() * 12 +
                 inArray[i].getMonth());

            if (difference >= 10 && difference <= 12)
            {
                counter++;
            }
        }

        CarOwner[] temp = new CarOwner[counter];

        int index = 0;

        for (int i = 0; i < inArray.length; i++)
        {
            int difference =
                totalMonths -
                (inArray[i].getYear() * 12 +
                 inArray[i].getMonth());

            if (difference >= 10 && difference <= 12)
            {
                temp[index] = inArray[i];
                index++;
            }
        }

        return temp;
    }

    /**
     * This method returns the string path of the output file so that users know where to get the output file.
     *
     * @return output file path
     */
    public String getOutputFileName()
    {
        return outputFileName;
    }
}
