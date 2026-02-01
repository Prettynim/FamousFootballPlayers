package Footballers;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JTextField;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * <pre>
 * Class        Validation
 * File         Validation.java
 * Description  Provides a number of boolean methods for validating different
 *              types using regular expressions
 * Environment  PC, Windows 11, jdk 25.0, netbean 28
 * Project      Famous Football Players Database
 * Platform     JDK 1.8.0_214; Netbeans IDE 11.3; Windows 10
 * Date         1/20/2026
 * History log  1/20/2026
 * @author      <i>Young Min Kim</i>
 * @version     1.0.0
 * @see         java.util.regex.Matcher
 * @see         java.util.regex.Pattern
 * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class Validation
{
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    *   Method       isDouble()
    *   Description  Validates that double value is entered
    *   Date         1/20/2026
    *   @return      boolean
    *   @param       fieldValue: String, input
    *   @author      <i>Young Min Kim</i>
    *   @see         java.util.regex.Matcher
    *   @see         java.util.regex.Pattern
    *   
    * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isDouble(String fieldValue)
    {
        Pattern pat = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    *   Method       isDouble()
    *   Description  Overloaded, validates that double value is entered
    *                within the required range
    *   Date         1/20/2026
    *   History log
    *   @param       fieldValue: String, input
    *   @param       lower: double, lower bound
    *   @param       upper: double, upper bound
    *   @return      boolean
    *   @author      <i>Young Min Kim</i>
    *   @see         java.util.regex.Matcher
    *   @see         java.util.regex.Pattern
    * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isDouble(String fieldValue, double lower, double upper)
    {
        boolean result = true;
        Pattern pat = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher mat = pat.matcher(fieldValue);
        
        if(mat.matches())
        {
            try
            {
                //check range
                double num = Double.parseDouble(fieldValue);
                if(num < lower || num > upper)
                {
                    result = false;
                }
            }
            catch(NumberFormatException ex)
            {
                result = false;
            }
        }
        else
        {
             result = false;
        }
        return result;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    *   Method       isInteger()
    *   Description  Validates that entered value is an integer
    *   @return      boolean
    *   @param       fieldValue: String, input
    *   @author      <i>Young Min Kim</i>
    *   @see         java.util.regex.Matcher
    *   @see         java.util.regex.Pattern
    *   Date         1/20/2026
    * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isInteger(String fieldValue)
    {
        Pattern pat = Pattern.compile("\\d+");
        Matcher mat = pat.matcher(fieldValue);
        return mat.matches();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        isEmpty
     * Description   Checks if a JTextField component is empty or contains only 
     * whitespace.
     * @param        fieldValue JTextField - The GUI component to check.
     * @return       boolean - True if empty, false if it contains data.
     * Date          1/27/2026
     * @author       Young Min Kim
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isEmpty(JTextField fieldValue)
    {
        String input = fieldValue.getText();
        return (input == null || input.isEmpty());
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    *   Method       isValidName()
    *   Description  Validates that JTextField is a valid city name
    *   @return      boolean
    *   @param       input: JTextField, input
    *   @author      <i>Young Min Kim</i>
    *   @see         java.util.regex.Matcher
    *   @see         java.util.regex.Pattern
    *   @see         javax.swing.JTextField;
    *   Date         1/20/2026
    * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static boolean isValidName(String input)
    {
        final short MAX_LENGTH = 40;
        final short MIN_LENGTH = 2;

        // Pattern allows letters, spaces, dots, apostrophes, and hyphens
        Pattern pat = Pattern.compile("^[a-zA-Z\\s\\.\\-\\']{2,40}$");
        Matcher mat = pat.matcher(input);
        return mat.matches() && input.length() <= MAX_LENGTH && input.length() >= MIN_LENGTH;
    }
}
