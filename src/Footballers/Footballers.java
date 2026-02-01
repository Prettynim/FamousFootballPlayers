package Footballers;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         Footballers.java
 * Description   Represents a professional football player. Inherits name 
 * and birthDate from Person. Implements Comparable for 
 * sorting by name.
 * Project       Famous Footballers Database
 * Course        CS 142, Winter 2026, Edmonds College
 * @author       <!>Young Min Kim<!>
 * Date          1/27/2026
 * History Log   1/25/2026, 1/27/2026 (Added inheritance and Extra Credit field)
 *</pre>
 ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public class Footballers extends Person implements Comparable<Footballers> 
{
    private String team;
    private double salary;
    private String country;
    private int gamesPlayed;
    private int goals;
    private String webSite; // New Field for Extra Credit
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Footballers
     * Description   Default constructor - creates an empty player object.
     * Date          1/27/2026
     * History Log   1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Footballers()
    {
        super(); // Calls Person default constructor
        team = "";          
        salary = 0.0;       
        country = "";       
        gamesPlayed = 0;    
        goals = 0;    
        webSite = "";
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Footballers() - Overloaded
     * Description   Initializes a player with all 8 properties provided.
     * @param        name String
     * @param        team String
     * @param        birthDate String
     * @param        salary double
     * @param        country String
     * @param        gamesPlayed int
     * @param        goals int
     * @param        webSite String
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Footballers(String name, String team, String birthDate, double salary, 
                       String country, int gamesPlayed, int goals, String webSite)
    {
        super(name, birthDate); // Initializes inherited fields from Person
        this.team = team;
        this.salary = salary;
        this.country = country;
        this.gamesPlayed = gamesPlayed;
        this.goals = goals;
        this.webSite = webSite;
    }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor   Footballers() - Copy Constructor
     * Description   Creates a new Player from an existing Player object.
     * (Fixed to include all fields for full credit #27)
     * @param        another Footballers
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Footballers(Footballers another)
    {
        super(another.getName(), another.getBirthDate());
        this.team = another.team;
        this.salary = another.salary;
        this.country = another.country;
        this.gamesPlayed = another.gamesPlayed;
        this.goals = another.goals;
        this.webSite = another.webSite;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getTeam
     * Description   Returns the team of the player.
     * @return       team String
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getTeam() 
    { 
        return team; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setTeam
     * Description   Sets the team of the player.
     * @param        team String
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setTeam(String team) 
    { 
        this.team = team; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getSalary
     * Description   Returns the salary of the player.
     * @return       salary double
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public double getSalary() 
    { 
        return salary; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setSalary
     * Description   Sets the salary of the player.
     * @param        salary double
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setSalary(double salary) 
    { 
        this.salary = salary; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getCountry
     * Description   Returns the country of the player.
     * @return       country String
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getCountry() 
    { 
        return country; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setCountry
     * Description   Sets the country of the player.
     * @param        country String
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setCountry(String country) 
    { 
        this.country = country; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getGamesPlayed
     * Description   Returns the total games played by the player.
     * @return       gamesPlayed int
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public int getGamesPlayed() 
    { 
        return gamesPlayed; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setGamesPlayed
     * Description   Sets the total games played by the player.
     * @param        gamesPlayed int
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setGamesPlayed(int gamesPlayed) 
    { 
        this.gamesPlayed = gamesPlayed; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getGoals
     * Description   Returns the total goals scored by the player.
     * @return       goals int
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public int getGoals() 
    { 
        return goals; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setGoals
     * Description   Sets the total goals scored by the player.
     * @param        goals int
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setGoals(int goals) 
    { 
        this.goals = goals; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        getWebSite
     * Description   Getter method to return the player's official website URL.
     * @return       String - The website URL of the player.
     * Date          1/27/2026
     * History Log   1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public String getWebSite() 
    { 
        return webSite; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        setWebSite
     * Description   Setter method to update the player's official website URL.
     * @param        webSite String - The new URL to be set for the player.
     * Date          1/27/2026
     * History Log   1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void setWebSite(String webSite) 
    { 
        this.webSite = webSite; 
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        compareTo
     * Description   Implements Comparable interface to sort players by name ascending.
     * @param        other Footballers
     * @return       int comparison result
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public int compareTo(Footballers other) 
    {
        return this.getName().compareToIgnoreCase(other.getName());
    }
/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        toString
     * Description   Returns a formatted string representation of the player data.
     * @return       String player information
     * Date          1/27/2026
     * @author       <!>Young Min Kim<!>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public String toString()
    {
        return "Name: " + getName() + 
               "\nTeam: " + team +
               "\nBirth Date: " + getBirthDate() +
               "\nSalary: " + String.format("$%,.2f", salary) +
               "\nCountry: " + country + 
               "\nGames Played: " + gamesPlayed + 
               "\nGoals: " + goals +
               "\nWebsite: " + webSite;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        equals
     * Description   Determines equality based on name, country, and games played.
     * (Follows Project Guideline #11)
     * @param        obj Object
     * @return       boolean true if equal, false otherwise
     * Date          1/27/2026
     * @author       Young Min Kim
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) 
        {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) 
        {
            return false;
        }
        
        Footballers other = (Footballers) obj;
        
        return this.getName().equalsIgnoreCase(other.getName()) && 
               this.getCountry().equalsIgnoreCase(other.getCountry()) &&
               this.getGamesPlayed() == other.getGamesPlayed();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        closeEnough
     * Description   Helper method to compare two double values within a tolerance.
     * @param        x First double
     * @param        y Second double
     * @return       boolean true if close enough
     * Date          1/27/2026
     * @author       Young Min Kim
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private boolean closeEnough(double x, double y)
    {
        final double EPSILON = 1E-9;
        return Math.abs(x - y) < EPSILON;
    }
}
