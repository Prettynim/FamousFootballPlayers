package Footballers;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         Person.java
 * Description   An abstract base class representing a person with a name and 
 * birth date. This class serves as the parent for the 
 * Footballers class to demonstrate inheritance.
 * Project       Famous Football Players
 * Platform      jdk 20.0.2; NetBeans IDE 19; PC Windows 11
 * Course        CS 142--Project 1, Winter 2026
 * @author       <!>Young Min Kim<!>
 * Date          1/27/2026
 * History Log   1/25/2026, 1/27/2026
 * @version      1.0.1
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public abstract class Person
{
    protected String name;
    protected String birthDate;

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Person() - Default
     * Description   Initializes a new Person object with empty strings for 
     * name and birth date.
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Person() 
    {
        this.name = "";
        this.birthDate = "";
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Person() - Overloaded
     * Description   Initializes a new Person object with the provided name 
     * and birth date.
     * @param        name String - The full name of the person.
     * @param        birthDate String - The birth date of the person.
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Person(String name, String birthDate) 
    {
        this.name = name;
        this.birthDate = birthDate;
    }

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getName
     * Description   Getter method to return the person's name.
     * @return       String - The name of the person.
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getName() 
    {
        return name;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setName
     * Description   Setter method to update the person's name.
     * @param        name String - The new name to set.
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setName(String name) 
    {
        this.name = name;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getBirthDate
     * Description   Getter method to return the person's birth date.
     * @return       String - The birth date of the person.
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getBirthDate() 
    {
        return birthDate;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setBirthDate
     * Description   Setter method to update the person's birth date.
     * @param        birthDate String - The new birth date to set.
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setBirthDate(String birthDate) 
    {
        this.birthDate = birthDate;
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        toString
     * Description   Returns a comma-delimited string of common data.
     * @return       String
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public String toString()
    {
        return name + "," + birthDate;
    }
}
