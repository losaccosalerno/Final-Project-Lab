
/**
 * Represents a citizen with a first name and last name.
 * This class provides constructors, accessor methods,
 * mutator methods, and a string representation of a citizen.
 *
 * @author Lorence Sacco-Salerno
 * @version v11.01.01.26
 * @since May 25, 2026
 */
public class Citizen
{
    private String firstName; 
    private String lastName;
    /**
     * no arg constructor
     * Constructs a Citizen object with default values.
     * Both the first name and last name are initialized
     * to "No Name".
     */
    public Citizen(){
        firstName = "No Name";
        lastName = "No Name";
    }
    
    /**
     * parameterized constructor
     * Constructs a Citizen object with a specified
     * first name and last name.
     *
     * @param firstname The citizen's first name.
     * @param lastname The citizen's last name.
     */
    public Citizen (String firstname, String lastname){
        this.firstName = firstname;
        this.lastName = lastname;
    }
    
    /**
     * setter for firstName
     * 
     * @param firstName The new first name.
     */
    public void setfirstName(String firstName){
        this.firstName=firstName;
    }
    /**
     * getter for firstName
     * Returns the citizen's first name.
     *
     * @return The first name of the citizen.
     */
    public String getfirstName(){
        return firstName;
    }
    
    /**
     * setter for lastName
     * 
     * @param lastName The new last name.
     */
    public void setlastName(String firstName){
        this.lastName=lastName;
    }
    /**
     * getter for lastName
     * Returns the citizen's last name.
     *
     * @return The last name of the citizen.
     */
    public String getlastName(){
        return lastName;
    }
    
    /**
     *  Returns a string representation of the citizen.
     * The first and last names are displayed together.
     * 
     * @return A string containing the citizen's full name.
     * Override toString for Citizen
     */
    public String toString(){
        return firstName + "  " + lastName;
    }
}// end citizen class