
/**
 * Represents a car owner. A CarOwner is a Citizen who has
 * a driver's license number and a vehicle registration
 * expiration date consisting of a month and year.
 *
 * @author Lorence Sacco-Salerno
 * @version v11.02.01.26
 * @since May 25,  2026 
 */
public class CarOwner extends Citizen {
    private String license;
    private int month;
    private int year;

    /**
     * no arg constructor for CarOwner
     * 
     * Constructs a CarOwner object with default values.
     * The inherited first and last names are initialized
     * by the Citizen default constructor. The license is
     * set to "Not Assigned" and the expiration month and
     * year are set to 0.
     */
    public CarOwner(){
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * parameterized constructor for CarOwner
     * Constructs a CarOwner object with specified values.
     *
     * @param firstName The owner's first name.
     * @param lastName The owner's last name.
     * @param license The driver's license number.
     * @param month The registration expiration month.
     * @param year The registration expiration year.
     */
    public CarOwner(String firstName, String lastName, String license, int month, int year){
        super(firstName, lastName);
        this.license=license;
        this.month=month;
        this.year=year;
    }

    /**
     * Sets the driver's license number.
     *
     * @param license The new license number.
     */
    public void setLicense(String License){
        this.license=license;
    }

    /**
     * getter for license
     * Returns the driver's license number.
     *
     * @return The license number.
     */
    public String getLicense(){
        return license;
    }

    /**
     * setter for month
     * Sets the registration expiration month.
     *
     * @param month The new expiration month.
     */
    public void setMonth(int Month){
        this.month=month;
    }

    /**
     * getter for month
     * Returns the registration expiration month.
     *
     * @return The expiration month.
     */
    public int getMonth(){
        return month;
    }

    /**
     * setter for year
     * Sets the registration expiration year.
     *
     * @param year The new expiration year.
     */
    public void setYear(int Year){
        this.year=year;
    }

    /**
     * getter for year
     * Returns the registration expiration year.
     *
     * @return The expiration year.
     */
    public int getYear(){
        return year;
    }

    /**
     * Returns a string representation of the CarOwner.
     * Includes the owner's name, license number, and
     * registration expiration date.
     *
     * @return A formatted string containing the car
     * owner's information.
     * Override for toString
     */
    public String toString(){
        String output = super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
        return output;
    }

}