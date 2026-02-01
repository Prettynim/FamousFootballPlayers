package Footballers;
import java.awt.*;
import javax.swing.*;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class         Splash.java
 * Description   A class representing the Splash screen used by the 
 * FootballersGUI to display a welcome image and a loading 
 * progress bar during application startup.
 * Project       Famous Football Players
 * Platform      jdk 20.0.2; NetBeans IDE 19; PC Windows 11
 * Course        CS 142--Project 1, Winter 2026
 * Hours         1 hour and 45 minutes
 * Date          1/27/2026
 * History Log   1/14/2026, 1/27/2026
 * @author       <i>Young Min Kim<i>
 * @version      1.0.0
 * @see          javax.swing.JWindow
 * @see          java.awt.Toolkit
 *</pre>
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/

public class Splash extends JWindow
{
    // duration is interger value in milliseconds for how long the Splash screen is visible
    private final int duration;
    JProgressBar loading = new JProgressBar(); //progress bar
    private int progress;
    
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       Splash()
     * Description  Sets duration to provided parameter
     * @param       dur int
     * @author      <i>Young Min Kim</i>
     * Date         1/24/2026
     * History Log  1/24/2026  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Splash(int dur)
    {
        duration = dur;
        UIManager.put("ProgressBar.selectionBackground", Color.black);
        UIManager.put("ProgressBar.selectionForeground", Color.white);
        UIManager.put("ProgressBar.foreground", new Color(50, 20, 20, 200)); //new color (68,32,128);
        loading = new JProgressBar(0,100);
        loading.setStringPainted(true);
    }
    // A simple little method to show a title screen in the center
    // of the screen for the amount of time given in the constructor
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       showSplash()
     * Description  A method to show a title screen in the center of the screen
     *              for the amount of time given in the constructor
     * @author      <i>Young Min Kim</i>
     * Date         1/24/2026
     * History Log  1/24/2026  
    *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/  
    public void showSplash()
    {
        JPanel content = (JPanel)getContentPane();
        content.setBackground(Color.lightGray);

        // Set the window's bounds, centering the window
        int width = 750;
        int height = 350;
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - width)/2;
        int y = (screen.height - height)/2;
        setBounds(x,y,width,height);

        // Build the splash screen
        JLabel label = new JLabel(new ImageIcon("src/Footballers/img/Loading Image.jpg"));
        JLabel copyrt = new JLabel("Copyright Famous Footballers Database, 2026", JLabel.CENTER);
        copyrt.setFont(new Font("Sans-Serif", Font.BOLD, 12));
        
        content.add(label, BorderLayout.CENTER);
        content.add(loading, BorderLayout.SOUTH);
        
        Color border = new Color(50, 20, 20, 55);
        content.setBorder(BorderFactory.createLineBorder(border, 10));

        setVisible(true);
        // Wait a little while, maybe while loading resources
        try 
        {
            //Increment the progress bar's value to 100 starting from 0
            incProgress(20);
            Thread.sleep(duration);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        setVisible(false);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       incProgress()
     * Description  Create inner class ProgressThread object, up, and start the
     *              thread
     * Date         1/14/2026
     * History Log  1/14/2026
     *</pre>
     * @author      <i>Young Min Kim</i>
     * @param       amount int
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void incProgress(int amount) throws InterruptedException
    {
        //Instantiate and start new thread
        ProgressThread up = new ProgressThread(amount);
        up.thread.start();
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Class        ProgressThread
     * Description  Nested class that handles the progress bar
     * @author      <i>Young Min Kim</i>
     * @param       amount int
     * Date         1/14/2026
     * History Log  1/14/2026
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    class ProgressThread 
    {
	private int amount;
	public ProgressThread(int amount)
	{
		this.amount = amount; 
	}

	private Thread thread = new Thread(new Runnable()
            {
		@Override
		public void run()
		{
			// Calculate sleep per step so the progress bar fills over the full duration
			while (progress < 100) 
			{
				progress++;
				try 
				{
					Thread.sleep(25); // controls speed of progress
				} 
				catch (InterruptedException ex) 
				{
                                    
				}
                                loading.setValue(progress);
			}
		}
            });
    }
}