package Footballers;

import java.awt.Toolkit;
import java.awt.print.PrinterException;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import javax.swing.filechooser.FileNameExtensionFilter;

/**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 *<pre>
 * Class        FootballersGUI.java
 * Description  A class representing the GUI used in maintaining a player 
 * database with advanced searching, sorting, and file I/O.
 * Project      Famous Football Players
 * Platform     jdk 20.0.2; NetBeans IDE 19; PC Windows 11
 * Course       CS 142--Project 1, Winter 2026, Edmonds College
 * @author      <i>Young Min Kim<i>
 * Date         1/27/2026
 * History Log  1/25/2026, 1/27/2026 (Added Advanced Search & Abstract Inheritance)
 * @see         javax.swing.JFrame
 * @see         java.awt.Toolkit
 *</pre>
 ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
public final class FootballersGUI extends javax.swing.JFrame
{   
    // class instance ArrayList of Footballers objects
    private final ArrayList<Footballers> players = new ArrayList<>();
    // external file name for players
    private String fileName = "src/Footballers/data/Player1.txt";
    private final DecimalFormat number = new DecimalFormat("#,##0");
    private final DecimalFormat dollars = new DecimalFormat("$#,##0");
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Constructor  FootballersGUI()
     * Description  Create an instance of the GUI form, set default buttons,
     * load initial data, and display the list.
     * @author      <i>Young Min Kim<i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    public FootballersGUI()
    {
        initComponents();
        this.getRootPane().setDefaultButton(addJButton);
        this.setIconImage(Toolkit.getDefaultToolkit().
                getImage("src/Footballers/img/Loading Image_small.jpg"));
        setLocationRelativeTo(null);
        readFromFile(fileName);
        displayPlayers();
        int index = footballersJList.getSelectedIndex();
        if(index >= 0)
            showPlayerData(footballersJList.getSelectedIndex());
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       readFromFile
     * Description  Reads players from a comma-delimited text file.
     * @param       file String representing the file path
     * @author      <i>Young Min Kim<i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public void readFromFile(String file)
    {
        players.clear();
        try (Scanner input = new Scanner(new File(file)))
        {
            while (input.hasNextLine())
            {
                String line = input.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] tokens = line.split(",");
                
                if (tokens.length != 8) 
                {
                    throw new IllegalArgumentException("Bad file format: expected 8 tokens, found " + tokens.length);
                }

                try
                {
                    Footballers player = new Footballers(
                            tokens[0].trim(),                     // Name
                            tokens[1].trim(),                     // Team
                            tokens[2].trim(),                     // BirthDate
                            Double.parseDouble(tokens[3].trim()), // Salary
                            tokens[4].trim(),                     // Country
                            Integer.parseInt(tokens[5].trim()),   // GamesPlayed
                            Integer.parseInt(tokens[6].trim()),   // Goals
                            tokens[7].trim()                      // URL (Extra Credit #1)
                    );
                    players.add(player);
                }
                catch (NumberFormatException e)
                {
                    throw new IllegalArgumentException("Bad file format: numeric error");
                }
            }
        }
        catch (FileNotFoundException e)
        {
            JOptionPane.showMessageDialog(null, file + " does not exist", 
                    "File Input Error", JOptionPane.WARNING_MESSAGE);
        }
        catch (IllegalArgumentException e)
        {
            // 이 팝업이 뜨는 이유는 tokens.length가 8이 아니기 때문입니다.
            JOptionPane.showMessageDialog(null, e.getMessage(), 
                    "File Input Error", JOptionPane.WARNING_MESSAGE);
            players.clear();
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       displayPlayers
     * Description  Updates the JList with player names based on current sort.
     * @author      <i>Young Min Kim<i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    @SuppressWarnings({"checked", "unchecked"})
    private void displayPlayers() 
    {
    int location = footballersJList.getSelectedIndex();   
    String[] displayArray = new String[players.size()];

    if (goalsJRadioButtonMenuItem.isSelected()) 
    {
        selectionSortByGoals(players);
        for (int i = 0; i < players.size(); i++) 
        {
            displayArray[i] = players.get(i).getName() + ", " + players.get(i).getGoals() + " goals";
        }
    } 
    else 
    {
        insertionSortByName(players);
        for (int i = 0; i < players.size(); i++) 
        {
            displayArray[i] = players.get(i).getName();
        }
    }
    footballersJList.setListData(displayArray);
    if (location >= 0 && location < players.size())
        footballersJList.setSelectedIndex(location);
    else if (!players.isEmpty())
        footballersJList.setSelectedIndex(0);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       showPlayerData
     * Description  Displays details of selected player in read-only fields.
     * @param       index int index in ArrayList
     * @author      <i>Young Min Kim<i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void showPlayerData(int index) 
    {
        if (index >= 0 && index < players.size()) 
        {
            Footballers player = players.get(index);
            String webPath = player.getWebSite();
            
            nameJTextField.setText(player.getName());
            teamJTextField.setText(player.getTeam());
            birthJTextField.setText(player.getBirthDate());
            salaryJTextField.setText(dollars.format(player.getSalary()));
            countryJTextField.setText(player.getCountry());
            gamesJTextField.setText(number.format(player.getGamesPlayed()));
            goalsJTextField.setText(number.format(player.getGoals()));   
            
            // Extra Credit #1 
            clickJLabel.setText("<html><a href=''>Click Here</a></html>");
            clickJLabel.setToolTipText("Go to: " + webPath); 
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       insertionSortByName
     * Description  Sorts players list by name using insertion sort.
     * @param       list ArrayList to be sorted
     * @author      <i>Young Min Kim<i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    //type here code for insertionSort
    public void insertionSortByName(ArrayList<Footballers> list)
    {
        int i, j;
        for (i = 1; i < players.size(); i++)
        {
            Footballers temp = players.get(i);
            j = i -1;
            while (j >=0 && players.get(j).getName().compareToIgnoreCase(temp.getName())>0)
            {
                players.set(j+1, players.get(j));
                j--;
            }
            players.set(j+1, temp);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       selectionSortByGoals
     * Description  Sorts players list by goals descending using selection sort.
     * @param       list ArrayList to be sorted
     * @author      <i>Young Min Kim<i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
        //type here code for selectionSort
    public void selectionSortByGoals(ArrayList<Footballers> list)
    {
        for(int i = 0; i < list.size(); i++)
        {
            int max = findMaxGoalsIndex(list, i);
            swap(list, i, max);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       findMaxGoalsIndex
     * Description  Finds index of player with most goals from a start point.
     * @param       list ArrayList 
     * @param       startIndex int
     * @return      int index of max value
     * Date         1/25/2026
     * History Log  1/25/2026
     * @author      <i>Young Min Kim</i>
    *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    //type here code for findMaximum
    public int findMaxGoalsIndex(ArrayList<Footballers> list, int startIndex)
    {
        int maxIndex = startIndex;
        for (int j = startIndex + 1; j < list.size(); j++)
        {
            if (list.get(j).getGoals() > list.get(maxIndex).getGoals())
                maxIndex = j;
        }
        return maxIndex;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       swap
     * Description  Swaps two players in the ArrayList.
     * @param       list ArrayList of players
     * @param       i int first index
     * @param       j int second index
     * Date         1/27/2026
     * History Log  1/27/2026
     * @author      <i>Young Min Kim<i>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    //type here code for swap
    public void swap(ArrayList<Footballers> list, int i, int j) 
    {
        Footballers temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        playerExists
     * Description   Determines if the player passed in parameter exists in the database.
     * @param        newPlayer Footballers object to check for existence.
     * @return       boolean true if player exists, false otherwise.
     * Date          1/27/2026
     * History Log   1/6/2026, 1/27/2026
     * @author       <i>Young Min Kim<i>
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public boolean playerExists(Footballers newPlayer) 
    {
    // Binary search requires the list to be sorted by the search key (name)
    insertionSortByName(players); 
    // Create a String array of names for the binarySearch method
    String[] names = new String[players.size()];
    for (int i = 0; i < players.size(); i++) {
        names[i] = players.get(i).getName();
    } 
    // Use your binarySearch method to check for existence
    return binarySearch(names, newPlayer.getName()) >= 0;
    }
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        menubuttonGroup = new javax.swing.ButtonGroup();
        titleJPanel = new javax.swing.JPanel();
        logoJLabel = new javax.swing.JLabel();
        titleJLabel = new javax.swing.JLabel();
        listJPanel = new javax.swing.JPanel();
        llistJScrollPane = new javax.swing.JScrollPane();
        footballersJList = new javax.swing.JList();
        displayJPanel = new javax.swing.JPanel();
        nameJLabel = new javax.swing.JLabel();
        nameJTextField = new javax.swing.JTextField();
        teamJLabel = new javax.swing.JLabel();
        teamJTextField = new javax.swing.JTextField();
        birthJLabel = new javax.swing.JLabel();
        birthJTextField = new javax.swing.JTextField();
        salaryJLabel = new javax.swing.JLabel();
        salaryJTextField = new javax.swing.JTextField();
        countryJLabel = new javax.swing.JLabel();
        countryJTextField = new javax.swing.JTextField();
        gamestJLabel = new javax.swing.JLabel();
        gamesJTextField = new javax.swing.JTextField();
        goalsJLabel = new javax.swing.JLabel();
        goalsJTextField = new javax.swing.JTextField();
        urlJLabel = new javax.swing.JLabel();
        clickJLabel = new javax.swing.JLabel();
        controlPanel = new javax.swing.JPanel();
        addJButton = new javax.swing.JButton();
        editJButton = new javax.swing.JButton();
        deleteJButton = new javax.swing.JButton();
        exitJButton = new javax.swing.JButton();
        playersJMenuBar = new javax.swing.JMenuBar();
        fileJMenu = new javax.swing.JMenu();
        newJMenuItem = new javax.swing.JMenuItem();
        printplayerJMenuItem = new javax.swing.JMenuItem();
        printformJMenuItem = new javax.swing.JMenuItem();
        saveJMenuItem = new javax.swing.JMenuItem();
        fileJSeparator = new javax.swing.JPopupMenu.Separator();
        exitJMenuItem = new javax.swing.JMenuItem();
        sortJMenu = new javax.swing.JMenu();
        nameJRadioButtonMenuItem = new javax.swing.JRadioButtonMenuItem();
        goalsJRadioButtonMenuItem = new javax.swing.JRadioButtonMenuItem();
        actionJMenu = new javax.swing.JMenu();
        addJMenuItem = new javax.swing.JMenuItem();
        deleteJMenuItem = new javax.swing.JMenuItem();
        editJMenuItem = new javax.swing.JMenuItem();
        searchJMenuItem = new javax.swing.JMenuItem();
        detailsJMenuItem = new javax.swing.JMenuItem();
        helpJMenu = new javax.swing.JMenu();
        aboutJMenuItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Famous Football Players Statistics");
        setIconImages(null);
        setResizable(false);

        logoJLabel.setFont(new java.awt.Font("Tahoma", 2, 24)); // NOI18N
        logoJLabel.setForeground(new java.awt.Color(51, 0, 0));
        logoJLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Footballers/img/Loading Image_small.jpg"))); // NOI18N

        titleJLabel.setFont(new java.awt.Font("Tempus Sans ITC", 2, 36)); // NOI18N
        titleJLabel.setForeground(new java.awt.Color(0, 153, 153));
        titleJLabel.setText("Famous Football Players");
        titleJLabel.setToolTipText("Famous Football Players");

        javax.swing.GroupLayout titleJPanelLayout = new javax.swing.GroupLayout(titleJPanel);
        titleJPanel.setLayout(titleJPanelLayout);
        titleJPanelLayout.setHorizontalGroup(
            titleJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titleJPanelLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(logoJLabel)
                .addGap(63, 63, 63)
                .addComponent(titleJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(106, Short.MAX_VALUE))
        );
        titleJPanelLayout.setVerticalGroup(
            titleJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, titleJPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(titleJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(logoJLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(titleJLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        titleJLabel.getAccessibleContext().setAccessibleDescription("");

        getContentPane().add(titleJPanel, java.awt.BorderLayout.NORTH);

        footballersJList.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        footballersJList.addListSelectionListener(new javax.swing.event.ListSelectionListener()
        {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt)
            {
                footballersJListValueChanged(evt);
            }
        });
        llistJScrollPane.setViewportView(footballersJList);

        javax.swing.GroupLayout listJPanelLayout = new javax.swing.GroupLayout(listJPanel);
        listJPanel.setLayout(listJPanelLayout);
        listJPanelLayout.setHorizontalGroup(
            listJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listJPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(llistJScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        listJPanelLayout.setVerticalGroup(
            listJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(llistJScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 406, Short.MAX_VALUE)
        );

        getContentPane().add(listJPanel, java.awt.BorderLayout.LINE_START);

        nameJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        nameJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        nameJLabel.setText("Name of player: ");
        nameJLabel.setToolTipText("Name of player");

        nameJTextField.setEditable(false);
        nameJTextField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        nameJTextField.setToolTipText("Enter the Player Name");

        teamJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        teamJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        teamJLabel.setText("Team:");
        teamJLabel.setToolTipText("Team");

        teamJTextField.setEditable(false);
        teamJTextField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        teamJTextField.setToolTipText("Enter the Team Name");

        birthJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        birthJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        birthJLabel.setText("Birth Date:");
        birthJLabel.setToolTipText("Birth Date");

        birthJTextField.setEditable(false);
        birthJTextField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        birthJTextField.setToolTipText("Enter the Birth Date");

        salaryJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        salaryJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        salaryJLabel.setText("Salary:");
        salaryJLabel.setToolTipText("Salary");

        salaryJTextField.setEditable(false);
        salaryJTextField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        salaryJTextField.setToolTipText("Enter the Salary");

        countryJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        countryJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        countryJLabel.setText("Representing country:");
        countryJLabel.setToolTipText("Representing country");

        countryJTextField.setEditable(false);
        countryJTextField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        countryJTextField.setToolTipText("Enter the Country");

        gamestJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        gamestJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        gamestJLabel.setText("Games Played:");
        gamestJLabel.setToolTipText("Games Played");

        gamesJTextField.setEditable(false);
        gamesJTextField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        gamesJTextField.setToolTipText("Enter the Game Played ");

        goalsJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        goalsJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        goalsJLabel.setText("Goals scored:");
        goalsJLabel.setToolTipText("Goals scored");

        goalsJTextField.setEditable(false);
        goalsJTextField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        goalsJTextField.setToolTipText("Enter the Goals scored");

        urlJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        urlJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        urlJLabel.setText("URL:");
        urlJLabel.setToolTipText("URL");

        clickJLabel.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        clickJLabel.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        clickJLabel.setToolTipText("Click Here");
        clickJLabel.addMouseListener(new java.awt.event.MouseAdapter()
        {
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                clickJLabelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout displayJPanelLayout = new javax.swing.GroupLayout(displayJPanel);
        displayJPanel.setLayout(displayJPanelLayout);
        displayJPanelLayout.setHorizontalGroup(
            displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(displayJPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(displayJPanelLayout.createSequentialGroup()
                        .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(countryJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(gamestJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(goalsJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(countryJTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE)
                            .addComponent(gamesJTextField)
                            .addComponent(goalsJTextField, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, displayJPanelLayout.createSequentialGroup()
                        .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(displayJPanelLayout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(salaryJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                                    .addGroup(displayJPanelLayout.createSequentialGroup()
                                        .addComponent(birthJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(12, 12, 12)))
                                .addGroup(displayJPanelLayout.createSequentialGroup()
                                    .addComponent(teamJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(12, 12, 12)))
                            .addGroup(displayJPanelLayout.createSequentialGroup()
                                .addComponent(nameJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)))
                        .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(nameJTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE)
                            .addComponent(teamJTextField)
                            .addComponent(birthJTextField)
                            .addComponent(salaryJTextField)))
                    .addGroup(displayJPanelLayout.createSequentialGroup()
                        .addComponent(urlJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(clickJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        displayJPanelLayout.setVerticalGroup(
            displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(displayJPanelLayout.createSequentialGroup()
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nameJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nameJTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(teamJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(teamJTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(birthJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(birthJTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(salaryJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(salaryJTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(countryJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(countryJTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(gamesJTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(gamestJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(goalsJTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(goalsJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(displayJPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(urlJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clickJLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        getContentPane().add(displayJPanel, java.awt.BorderLayout.CENTER);

        controlPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        controlPanel.setMinimumSize(new java.awt.Dimension(299, 45));
        controlPanel.setLayout(new java.awt.GridLayout(1, 5, 5, 5));

        addJButton.setBackground(new java.awt.Color(204, 255, 204));
        addJButton.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        addJButton.setMnemonic('A');
        addJButton.setText("Add");
        addJButton.setToolTipText("Add new player");
        addJButton.setMinimumSize(new java.awt.Dimension(57, 45));
        addJButton.setPreferredSize(new java.awt.Dimension(57, 35));
        addJButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                addJButtonActionPerformed(evt);
            }
        });
        controlPanel.add(addJButton);

        editJButton.setBackground(new java.awt.Color(204, 255, 204));
        editJButton.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        editJButton.setMnemonic('E');
        editJButton.setText("Edit");
        editJButton.setToolTipText("Edit player. Press Enter in any of the JTextFields to confirm changes...");
        editJButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                editJButtonActionPerformed(evt);
            }
        });
        controlPanel.add(editJButton);

        deleteJButton.setBackground(new java.awt.Color(204, 255, 204));
        deleteJButton.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        deleteJButton.setMnemonic('D');
        deleteJButton.setText("Delete");
        deleteJButton.setToolTipText("Delete player");
        deleteJButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                deleteJButtonActionPerformed(evt);
            }
        });
        controlPanel.add(deleteJButton);

        exitJButton.setBackground(new java.awt.Color(204, 255, 204));
        exitJButton.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        exitJButton.setMnemonic('x');
        exitJButton.setText("Exit");
        exitJButton.setToolTipText("Exit application");
        exitJButton.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                exitJButtonActionPerformed(evt);
            }
        });
        controlPanel.add(exitJButton);

        getContentPane().add(controlPanel, java.awt.BorderLayout.SOUTH);

        fileJMenu.setMnemonic('F');
        fileJMenu.setText("File");

        newJMenuItem.setMnemonic('N');
        newJMenuItem.setText("New");
        newJMenuItem.setToolTipText("Load new Player database");
        newJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                newJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(newJMenuItem);

        printplayerJMenuItem.setMnemonic('y');
        printplayerJMenuItem.setText("Print ");
        printplayerJMenuItem.setToolTipText("Print ");
        printplayerJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                printplayerJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printplayerJMenuItem);

        printformJMenuItem.setMnemonic('P');
        printformJMenuItem.setText("Print form");
        printformJMenuItem.setToolTipText("Print form as GUI");
        printformJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                printformJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(printformJMenuItem);

        saveJMenuItem.setMnemonic('S');
        saveJMenuItem.setText("Save");
        saveJMenuItem.setToolTipText("Save data of player to external text file");
        saveJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                saveJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(saveJMenuItem);
        fileJMenu.add(fileJSeparator);

        exitJMenuItem.setMnemonic('x');
        exitJMenuItem.setText("Exit");
        exitJMenuItem.setToolTipText("Exit");
        exitJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                exitJMenuItemActionPerformed(evt);
            }
        });
        fileJMenu.add(exitJMenuItem);

        playersJMenuBar.add(fileJMenu);

        sortJMenu.setMnemonic('S');
        sortJMenu.setText("Sort");

        menubuttonGroup.add(nameJRadioButtonMenuItem);
        nameJRadioButtonMenuItem.setMnemonic('n');
        nameJRadioButtonMenuItem.setSelected(true);
        nameJRadioButtonMenuItem.setText("By Name");
        nameJRadioButtonMenuItem.setToolTipText("Sort by name and display only name");
        nameJRadioButtonMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                nameJRadioButtonMenuItemActionPerformed(evt);
            }
        });
        sortJMenu.add(nameJRadioButtonMenuItem);

        menubuttonGroup.add(goalsJRadioButtonMenuItem);
        goalsJRadioButtonMenuItem.setMnemonic('G');
        goalsJRadioButtonMenuItem.setText("By Goals scored");
        goalsJRadioButtonMenuItem.setToolTipText("Sort by Goals");
        goalsJRadioButtonMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                goalsJRadioButtonMenuItemActionPerformed(evt);
            }
        });
        sortJMenu.add(goalsJRadioButtonMenuItem);

        playersJMenuBar.add(sortJMenu);

        actionJMenu.setMnemonic('t');
        actionJMenu.setText("DataBase Management");

        addJMenuItem.setMnemonic('A');
        addJMenuItem.setText("Add ");
        addJMenuItem.setToolTipText("Add ");
        addJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                addJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(addJMenuItem);

        deleteJMenuItem.setMnemonic('D');
        deleteJMenuItem.setText("Delete");
        deleteJMenuItem.setToolTipText("Delete");
        deleteJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                deleteJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(deleteJMenuItem);

        editJMenuItem.setMnemonic('E');
        editJMenuItem.setText("Edit ");
        editJMenuItem.setToolTipText("Edit");
        editJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                editJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(editJMenuItem);

        searchJMenuItem.setMnemonic('r');
        searchJMenuItem.setText("Search ");
        searchJMenuItem.setToolTipText("Search");
        searchJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                searchJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(searchJMenuItem);

        detailsJMenuItem.setMnemonic('t');
        detailsJMenuItem.setText("Details");
        detailsJMenuItem.setToolTipText("Details");
        detailsJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                detailsJMenuItemActionPerformed(evt);
            }
        });
        actionJMenu.add(detailsJMenuItem);

        playersJMenuBar.add(actionJMenu);

        helpJMenu.setMnemonic('H');
        helpJMenu.setText("Help");

        aboutJMenuItem.setMnemonic('A');
        aboutJMenuItem.setText("About");
        aboutJMenuItem.setToolTipText("About");
        aboutJMenuItem.addActionListener(new java.awt.event.ActionListener()
        {
            public void actionPerformed(java.awt.event.ActionEvent evt)
            {
                aboutJMenuItemActionPerformed(evt);
            }
        });
        helpJMenu.add(aboutJMenuItem);

        playersJMenuBar.add(helpJMenu);

        setJMenuBar(playersJMenuBar);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    //Event handler for clearing the form--needs Javadocs here
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        clearAll
     * Description   Clears all JTextFields on the main form, disables the 
     * JList to prevent selection conflicts, and sets text fields to 
     * editable mode for manual data entry.
     * Date          1/27/2026
     * History Log   1/15/2026, 1/27/2026
     * @author       <i>Young Min Kim<i>
     *</pre>
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void clearAll()
    {
        //Clear and set JTextFields visible
        footballersJList.setEnabled(false);
        nameJTextField.setText("");
        nameJTextField.setEditable(true);
        teamJTextField.setText("");
        teamJTextField.setEditable(true);
        birthJTextField.setText("");
        birthJTextField.setEditable(true);
        salaryJTextField.setText("");
        salaryJTextField.setEditable(true);
        countryJTextField.setText("");
        countryJTextField.setEditable(true);
        gamesJTextField.setText("");
        gamesJTextField.setEditable(true);
        goalsJTextField.setText("");
        goalsJTextField.setEditable(true);
        nameJTextField.requestFocus();       
    }
    
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        addJButtonActionPerformed
     * Description   Event handler for adding a new player. It invokes the 
     * AddPlayer modal JDialog, retrieves the new player object, 
     * checks for duplicates using playerExists, and updates 
     * both the ArrayList and the external text file.
     * @param        evt java.awt.event.ActionEvent
     * Date          1/27/2026
     * History Log   1/22/2026, 1/27/2026
     * @author       <i>Young Min Kim<i>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void addJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_addJButtonActionPerformed
    {//GEN-HEADEREND:event_addJButtonActionPerformed
        try
        {
            // Create and display a new AddDialog
            AddPlayer addPlayerForm = new AddPlayer(this, true);
            addPlayerForm.setVisible(true);
            
            // The modal dialog takes focus, upon regaining focus:
            Footballers newPlayer = addPlayerForm.getPlayer();
            if (newPlayer != null)
            {
                if (!playerExists(newPlayer))
                {
                    players.add(newPlayer);
                    displayPlayers();
                    savePlayers(fileName);
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Player already exists "
                            + "in the database.", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
                }
                
            }
        }
        catch (NullPointerException nullex)
        {
            JOptionPane.showMessageDialog(null, "Player not Added", 
                "Add Player Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_addJButtonActionPerformed
    //Event handler for clearing the form--needsJavadocs
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       newJMenuItemActionPerformed
     * Description  Displays JFileChooser to load a new database text file.
     * @param       evt java.awt.event.ActionEvent
     * Date         1/27/2026
     * History Log  1/6/2026
     * @author      <i>Young Min Kim<i>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void newJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_newJMenuItemActionPerformed
    {//GEN-HEADEREND:event_newJMenuItemActionPerformed
        // Bring up JFileChooser to select file in current directory
        JFileChooser chooser= new JFileChooser("src/Footballers/data");
        //Filter only text files
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
            "Txt Files", "txt");
        chooser.setFileFilter(filter);
        int choice = chooser.showOpenDialog(null);
        if (choice == JFileChooser.APPROVE_OPTION)
        {
            //Clear existing players ArryList and JList
            players.clear();
            footballersJList.removeAll();
            File chosenFile = chooser.getSelectedFile();
            fileName = chosenFile.getPath();
                     
            readFromFile(fileName);
            displayPlayers();
        }
        else //weird I/O error
        {
//            JOptionPane.showMessageDialog(null, "Unable to read file",
//                "File input Error", JOptionPane.WARNING_MESSAGE);
        }

}//GEN-LAST:event_newJMenuItemActionPerformed

    //Event handler for printing the form--needsJavadocs
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       printJMenuItem1ActionPerformed()
     * Description  Event handler for printJMenuItem to to print the form as a GUI.
     * @param       evt ActionEvent
     * @author      <i>Young Min Kim</i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printformJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_printformJMenuItemActionPerformed
    {//GEN-HEADEREND:event_printformJMenuItemActionPerformed
        PrintUtilities.printComponent(this);
}//GEN-LAST:event_printformJMenuItemActionPerformed

    //Event handler to end the application--needsJavadocs
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exitJButtonActionPerformed
     * Description  Terminates the application.
     * @param       evt java.awt.event.ActionEvent
     * Date         1/27/2026
     * History Log  1/20/2026
     * @author      <i>Young Min Kim<i>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void exitJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_exitJMenuItemActionPerformed
    {//GEN-HEADEREND:event_exitJMenuItemActionPerformed
        exitJButtonActionPerformed(evt);
}//GEN-LAST:event_exitJMenuItemActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        nameJRadioButtonMenuItemActionPerformed
     * Description   Event handler for the nameJRadioButtonMenuItem. It triggers
     * the displayPlayers method to sort the footballers list 
     * alphabetically by name and refresh the JList display.
     * @param        evt java.awt.event.ActionEvent
     * Date          1/27/2026
     * History Log   1/6/2026, 1/27/2026
     * @author       <i>Young Min Kim<i>
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void nameJRadioButtonMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_nameJRadioButtonMenuItemActionPerformed
    {//GEN-HEADEREND:event_nameJRadioButtonMenuItemActionPerformed
        // display players sorted by last name
        displayPlayers();
}//GEN-LAST:event_nameJRadioButtonMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        goalsJRadioButtonMenuItemActionPerformed
     * Description   Event handler for the goalsJRadioButtonMenuItem. It triggers
     * the displayPlayers method to sort the footballers list 
     * by total goals scored (descending) and refresh the JList.
     * @param        evt java.awt.event.ActionEvent
     * Date          1/27/2026
     * History Log   1/6/2026, 1/27/2026
     * @author       <i>Young Min Kim<i>
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void goalsJRadioButtonMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_goalsJRadioButtonMenuItemActionPerformed
    {//GEN-HEADEREND:event_goalsJRadioButtonMenuItemActionPerformed
        // display players sorted by level
        displayPlayers();
}//GEN-LAST:event_goalsJRadioButtonMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    *  Method       addJMenuItemActionPerformed()
    *  Description  Event handler for addJMenuItem to invoke the addJButton
    *  @param       evt--AcutionEvent
    *  @author      <i>Young Min Kim</i>
    *  Date         1/22/2026
    *  Hostory log  1/22/2026
    * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void addJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_addJMenuItemActionPerformed
    {//GEN-HEADEREND:event_addJMenuItemActionPerformed
        // call buttonAddActionPerformed
        addJButtonActionPerformed(evt);
}//GEN-LAST:event_addJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       deleteJMenuItemActionPerformed
     * Description  Deletes the selected player from list and file after confirmation.
     * @param       evt java.awt.event.ActionEvent
     * Date         1/27/2026
     * History Log  1/19/2026
     * @author      <i>Young Min Kim<i>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void deleteJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_deleteJMenuItemActionPerformed
    {//GEN-HEADEREND:event_deleteJMenuItemActionPerformed
        // Delete selected player, do nothing on Cancel
       deleteJButtonActionPerformed(evt);
}//GEN-LAST:event_deleteJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       editJButtonActionPerformed
     * Description  Invokes the EditPlayer JDialog to modify selected player data.
     * @param       evt java.awt.event.ActionEvent
     * Date         1/27/2026
     * History Log  1/22/2026
     * @author      <i>Young Min Kim<i>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void editJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_editJMenuItemActionPerformed
    {//GEN-HEADEREND:event_editJMenuItemActionPerformed
        // call buttonEditActionPerformed
        editJButton.doClick();
}//GEN-LAST:event_editJMenuItemActionPerformed
    //Event handler to display the About form--needsJavadocs
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       aboutJMenuItemActionPerformed
     * Description  Event handler for aboutJMenuItem to show the About form.
     * @param       evt ActionEvent
     * @author      <i>Young Min Kim</i>
     * Date         1/13/2026
     * History Log  1/13/2026
     *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void aboutJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_aboutJMenuItemActionPerformed
    {//GEN-HEADEREND:event_aboutJMenuItemActionPerformed
       //Display About form
        About aboutWindow = new About(this, false);
        aboutWindow.setVisible(true);
}//GEN-LAST:event_aboutJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       searchJMenuItemActionPerformed
     * Description  Extra Credit: Implements Advanced Search by Name, Team, or Country.
     * @param       evt java.awt.event.ActionEvent
     * @author      <i>Young Min Kim<i>
     * Date         1/27/2026
     * History Log  1/27/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void searchJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_searchJMenuItemActionPerformed
    {//GEN-HEADEREND:event_searchJMenuItemActionPerformed
        String[] options = {"Name", "Team", "Country"};
        int selection = JOptionPane.showOptionDialog(null, "Search by:", "Advanced Search",
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (selection == -1) return; // User closed dialog

        String searchKey = JOptionPane.showInputDialog("Enter search term:");
        if (searchKey == null || searchKey.trim().isEmpty()) return;

        int foundIndex = -1;
        for (int i = 0; i < players.size(); i++) 
        {
            String dataToCompare = "";
            switch (selection) 
            {
                case 0: dataToCompare = players.get(i).getName(); break;    // Name
                case 1: dataToCompare = players.get(i).getTeam(); break;    // Team
                case 2: dataToCompare = players.get(i).getCountry(); break; // Country
            }
            if (dataToCompare.toLowerCase().contains(searchKey.toLowerCase())) 
            {
                foundIndex = i;
                break; 
            }
        }
        if (foundIndex != -1) 
        {
            footballersJList.setSelectedIndex(foundIndex);
            showPlayerData(foundIndex);
        } 
        else 
        {
            JOptionPane.showMessageDialog(null, "No player found matching: " + searchKey);
        }
    }//GEN-LAST:event_searchJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       searchPlayer()
     * Description  Search for a player by name and highlight if found 
     * @param       playerName String
     * @author      <i>Young Min Kim</i>
     * Date         1/27/2026
     * History Log  1/27/2026
     *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void searchPlayer(String playerName)
    {
        if ((playerName != null) && (playerName.length() > 0))
        {
            //Sort the JList of player name by name
            nameJRadioButtonMenuItem.setSelected(true);
            displayPlayers();
            
            //Create a String array of player names
            String[] playerArray = new String[players.size()];
            for (int i = 0; i < playerArray.length; i++)
                playerArray[i] = players.get(i).getName().toLowerCase();
            //Find index of player
            //int index = binarySearch(playerArray, playerName.toLowerCase());
            int index = linearSearch(playerArray, playerName.toLowerCase());
            if (index < 0)
            {
                JOptionPane.showMessageDialog(null, "Player " + playerName +
                    " not Found", "Search Result", JOptionPane.WARNING_MESSAGE);
                footballersJList.setSelectedIndex(0);
            }
            else
                footballersJList.setSelectedIndex(index);
        }
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       linearSearch()
     * Description  Event handler to search player by name using the linear
     *              search algorithm and to display its index if found and -1
     *              if not found
     * @return      index int
     * @param       playerArray String[]
     * @param       playerName String
     * @author      <i>Young Min Kim</i>
     * Date         1/27/2026
     * History Log  1/27/2026
     *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private int linearSearch(String[] playerArray, String playerName)
    {
        int index = -1;
        boolean found = false;
        for (int i = 0; i < playerArray.length && !found; i++)
        {
            if(playerArray[i].toLowerCase().contains(playerName.toLowerCase()))
            {
                index = i;
                found = true;
            }
        }
        return index;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       binarySearch()
     * Description  Search by player name using the binary search method.
     *              Return -1 if player is not found
     * @param       playerArray String[]
     * @param       playerName String
     * @return      middle int, index of where player is found
     * @author      <i>Young Min Kim</i>
     * Date         1/26/2026
     * History Log  1/26/2026
     *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private static int binarySearch(String[] playerArray, String playerName)
    {
        int low = 0;                    //low subscript
        int high = playerArray.length - 1;    //high subscript
        int middle;
        
        while (low <= high)
        {
            middle = ( low + high ) / 2;
            if ( playerName.equalsIgnoreCase(playerArray[middle]))    //exact match
            //if (array[middle].contains(key))     //partail match does not work
                return middle;
            else if (playerName.compareToIgnoreCase(playerArray[ middle ] ) < 0)
                high = middle - 1;  // search low end of array
            else
                low = middle + 1;   // search high end of array
        }
        return -1;  //playerName not found
    }
    //Event handler to close the application--needsJavadocs
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       exitJButtonActionPerformed()
     * Description  Event handler for exit.
     * @param       evt ActionEvent
     * @author      <i>Young Min Kim</i>
     * Date         1/20/2026
     * History Log  1/20/2026
     *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void exitJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_exitJButtonActionPerformed
    {//GEN-HEADEREND:event_exitJButtonActionPerformed
        System.exit(0);
    }//GEN-LAST:event_exitJButtonActionPerformed

    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       footballersJListValueChanged
     * Description  Call showPlayerData() to display player's data when value in
     *              footballersJList has changed
     * Date         1/26/2026
     * History Log  1/26/2026
     * @author      <i>Young Min Kim</i>
     * @param       evt javax.swing.event.ListSelectionEvent
    *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/ 
    private void footballersJListValueChanged(javax.swing.event.ListSelectionEvent evt)//GEN-FIRST:event_footballersJListValueChanged
    {//GEN-HEADEREND:event_footballersJListValueChanged
       int index = (footballersJList.getSelectedIndex());
       if (index >=0)
           showPlayerData(index);
    }//GEN-LAST:event_footballersJListValueChanged
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    *  Method       editJButtonActionPerformed()
    *  Description  Event handler for editJButton to edit selected player
    *  @param       evt--AcutionEvent
    *  @author      <i>Young Min Kim</i>
    *  Date         1/22/2026
    *  Hostory log  1/22/2026
    * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void editJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_editJButtonActionPerformed
    {//GEN-HEADEREND:event_editJButtonActionPerformed
        try
        {
            String playerName = footballersJList.getSelectedValue().toString();
            if(playerName.contains(","))
                playerName = playerName.substring(0,playerName.indexOf(','));
            
            Footballers playerToEdit = new Footballers(findPlayer(playerName));
            int index = footballersJList.getSelectedIndex();
            EditPlayer editForm = new EditPlayer(playerToEdit);
            editForm.setVisible(true);
            if (editForm.getPlayer() != null)
            {
               players.remove(index);
               players.add(editForm.getPlayer());
               savePlayers(fileName);
               displayPlayers();
            }
        }
        catch (NullPointerException nullex)
        {
            JOptionPane.showMessageDialog(null, "Player not Edited",
                    "Edit Player Error", JOptionPane.WARNING_MESSAGE);
            footballersJList.setVisible(true);
            footballersJList.setSelectedIndex(0);           
        }
    }//GEN-LAST:event_editJButtonActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * <pre>
    *  Method       findPlayer()
    *  Description  Search for a player by name and return the player if found
    *  @param       playerName String
    *  @return      Footballers
    *  @author      <i>Young Min Kim</i>
    *  Date         1/22/2026
    *  Hostory log  1/22/2026
    * </pre>
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public Footballers findPlayer(String playerName)
    {
        int index = -1;
        //make sure JList is sorted by name
        nameJRadioButtonMenuItem.doClick();
        for (int i = 0; i < players.size(); i++)
        {
            if (playerName.equalsIgnoreCase(players.get(i).getName()))
                index = i;
        }
        if (index >=0)
        {
            footballersJList.setSelectedIndex(index);
            return players.get(index);
        }
        else
            return null;
    }
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       deleteJButtonActionPerformed
     * Description  Event handler for deleteJButton to delete selected players.
     * @param       evt ActionEvent
     * @author      <i>Young Min Kim</i>
     * Date         1/19/2026
     * History Log  1/19/2026
     *</pre>     
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void deleteJButtonActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_deleteJButtonActionPerformed
    {//GEN-HEADEREND:event_deleteJButtonActionPerformed
       // Delete selected player, do nothing on Cancel
        int index = footballersJList.getSelectedIndex();
        if (index != -1)
        {   
            String name = players.get(index).getName();
            int result = JOptionPane.showConfirmDialog(null, 
                    "Are you sure you wish to delete " + name + "?", "Delete Player",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
            if (result == JOptionPane.YES_OPTION)    //confirm delete selected player
            {
                players.remove(index);
                displayPlayers();
                savePlayers(fileName);
            }
        }
        else 
        {
                JOptionPane.showMessageDialog(null, "Please select a player to delete.",
                    "Selection Required", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_deleteJButtonActionPerformed
   /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       savePlayers
     * Description  Saves the current ArrayList data back to the external text file.
     * @param       file String destination path
     * @author      <i>Young Min Kim<i>
     * Date         1/25/2026
     * History Log  1/25/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void savePlayers(String file)
    {
        try
        {
            FileWriter filePointer = new FileWriter(file, false);
            PrintWriter output = new PrintWriter(filePointer);
            for(int index = 0; index < players.size(); index++)
            {
                Footballers tempPlayer = players.get(index);
                String line = tempPlayer.getName() + "," +
                              tempPlayer.getTeam() + "," +
                              tempPlayer.getBirthDate() + "," +
                              tempPlayer.getSalary() + "," +
                              tempPlayer.getCountry() + "," +
                              tempPlayer.getGamesPlayed() + "," +
                              tempPlayer.getGoals() + "," + 
                              tempPlayer.getWebSite();
                // do not add an extra blank line to end of file
                if(index == players.size() - 1)
                    output.write(line);
                else
                    output.write(line + "\n");
            }
            output.close();
        }
        catch (IOException ex)
        {
            JOptionPane.showMessageDialog(null, "Player not Saved", "Save Error", 
                    JOptionPane.WARNING_MESSAGE);
            footballersJList.setVisible(true);
            footballersJList.setSelectedIndex(0);
            }
        }
     /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        printplayerJMenuItemActionPerformed
     * Description   Event handler for the printplayer menu item. 
     * @param        evt java.awt.event.ActionEvent - The print action event.
     * Date          1/27/2026
     * History Log   1/25/2026, 1/27/2026
     * @author       <i>Young Min Kim<i>
     *</pre>     
     *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void printplayerJMenuItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printplayerJMenuItemActionPerformed
        // TODO add your handling code here:
        int index = footballersJList.getSelectedIndex();
        JTextArea printArea = new JTextArea();
        if(index >= 0)
        {
            try
            {
                Footballers temp = new Footballers(players.get(index));
                String output = "Football Player Information\n" +
                                "----------------------------\n" +
                                "Name: " + temp.getName() + "\n" +
                                "Team: " + temp.getTeam() + "\n" +
                                "Birth Date: " + temp.getBirthDate() + "\n" +
                                "Salary: " + dollars.format(temp.getSalary()) + "\n" +
                                "Country: " + temp.getCountry() + "\n" +
                                "Games Played: " + temp.getGamesPlayed() + "\n" +
                                "Goals Scored: " + temp.getGoals() + "\n";
                printArea.setText(output);
                printArea.print();             
            }
            catch (PrinterException ex)
            {
                JOptionPane.showMessageDialog(null, "Player Info not Printed",
                    "Print Error", JOptionPane.WARNING_MESSAGE);
            }
        }  
    }//GEN-LAST:event_printplayerJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    * Method       saveJMenuItemActionPerformed
    * Description  Event handler for the Save menu item. It triggers the 
    * savePlayers method to write the current data to the active file.
    * @param       evt java.awt.event.ActionEvent
    * @author      <i>Young Min Kim<i>
    * @date        1/25/2026
 *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void saveJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_saveJMenuItemActionPerformed
    {//GEN-HEADEREND:event_saveJMenuItemActionPerformed
        // TODO add your handling code here:
        int index = footballersJList.getSelectedIndex();
        
        if (index >= 0) {
            try {
                String playerName = footballersJList.getSelectedValue().toString();
                if (playerName.contains(",")) {
                    playerName = playerName.substring(0, playerName.indexOf(','));
                }
                
                String playerFilePath = "src/Footballers/Data/" + playerName + ".txt";
                
                FileWriter filePointer = new FileWriter(playerFilePath, false);
                PrintWriter output = new PrintWriter(filePointer);
                
                // Use the index directly since the list matches the ArrayList
                Footballers playerToSave = players.get(index);
                
                if (playerToSave != null) {
                    output.print(playerToSave.toString());
                    output.close();
                    
                    JOptionPane.showMessageDialog(null, 
                        "\"" + playerName + "\" stats saved to \"" + playerName + ".txt\"", 
                        "Save Successful", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error writing to file: " + ex.getMessage(), 
                        "File Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Please select a player from the list to save.", 
                    "Selection Required", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_saveJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method       detailsJMenuItemActionPerformed
     * Description  Displays the Details JDialog for the selected player.
     * @param       evt java.awt.event.ActionEvent
     * Date         1/27/2026
     * History Log  1/25/2026
     * @author      <i>Young Min Kim<i>
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void detailsJMenuItemActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_detailsJMenuItemActionPerformed
    {//GEN-HEADEREND:event_detailsJMenuItemActionPerformed
        // TODO add your handling code here:
        int index = footballersJList.getSelectedIndex();
        if (index >= 0) {
            Footballers selectedPlayer = players.get(index);         
            
            // This 'this' now refers correctly to the FootballersGUI instance
            Details detailsDialog = new Details(this, true, selectedPlayer);
            detailsDialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a player first.", 
                "Selection Required", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_detailsJMenuItemActionPerformed
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
     *<pre>
     * Method        clickJLabelMouseClicked
     * Description   Event handler for clickJLabel. Opens the player's 
     * website in the default system browser.
     * @param        evt java.awt.event.MouseEvent
     * @author       <i>Young Min Kim<i>
     * Date          1/27/2026
     *</pre>
     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    private void clickJLabelMouseClicked(java.awt.event.MouseEvent evt)//GEN-FIRST:event_clickJLabelMouseClicked
    {//GEN-HEADEREND:event_clickJLabelMouseClicked
        // TODO add your handling code here:                                      
        try 
        {
            int index = footballersJList.getSelectedIndex();
            if (index != -1)
            {
                String url = players.get(index).getWebSite();
                if (java.awt.Desktop.isDesktopSupported() && url != null && !url.isEmpty()) 
                {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(url));
                }
            }
        } 
        catch (Exception ex) 
        {
            JOptionPane.showMessageDialog(this, "Link Error: " + ex.getMessage(),
                    "Browser Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_clickJLabelMouseClicked
      
    /**~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    *<pre>
     * Method       main()
     * Description  Displays splash screen and main Footballers GUI form
     * Date         1/27/2026     
     * History log 
     * @param       args is the command line string array
     * @author      <i>Young Min Kim</i>
     *</pre>
    *~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~*/
    public static void main(String args[])
    {      
        // show splash screen
        Splash mySplash = new Splash(3000);
        mySplash.showSplash();

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable()
        {
            @Override
            public void run()
            {
                new FootballersGUI().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem aboutJMenuItem;
    private javax.swing.JMenu actionJMenu;
    private javax.swing.JButton addJButton;
    private javax.swing.JMenuItem addJMenuItem;
    private javax.swing.JLabel birthJLabel;
    private javax.swing.JTextField birthJTextField;
    private javax.swing.JLabel clickJLabel;
    private javax.swing.JPanel controlPanel;
    private javax.swing.JLabel countryJLabel;
    private javax.swing.JTextField countryJTextField;
    private javax.swing.JButton deleteJButton;
    private javax.swing.JMenuItem deleteJMenuItem;
    private javax.swing.JMenuItem detailsJMenuItem;
    private javax.swing.JPanel displayJPanel;
    private javax.swing.JButton editJButton;
    private javax.swing.JMenuItem editJMenuItem;
    private javax.swing.JButton exitJButton;
    private javax.swing.JMenuItem exitJMenuItem;
    private javax.swing.JMenu fileJMenu;
    private javax.swing.JPopupMenu.Separator fileJSeparator;
    private javax.swing.JList footballersJList;
    private javax.swing.JTextField gamesJTextField;
    private javax.swing.JLabel gamestJLabel;
    private javax.swing.JLabel goalsJLabel;
    private javax.swing.JRadioButtonMenuItem goalsJRadioButtonMenuItem;
    private javax.swing.JTextField goalsJTextField;
    private javax.swing.JMenu helpJMenu;
    private javax.swing.JPanel listJPanel;
    private javax.swing.JScrollPane llistJScrollPane;
    private javax.swing.JLabel logoJLabel;
    private javax.swing.ButtonGroup menubuttonGroup;
    private javax.swing.JLabel nameJLabel;
    private javax.swing.JRadioButtonMenuItem nameJRadioButtonMenuItem;
    private javax.swing.JTextField nameJTextField;
    private javax.swing.JMenuItem newJMenuItem;
    private javax.swing.JMenuBar playersJMenuBar;
    private javax.swing.JMenuItem printformJMenuItem;
    private javax.swing.JMenuItem printplayerJMenuItem;
    private javax.swing.JLabel salaryJLabel;
    private javax.swing.JTextField salaryJTextField;
    private javax.swing.JMenuItem saveJMenuItem;
    private javax.swing.JMenuItem searchJMenuItem;
    private javax.swing.JMenu sortJMenu;
    private javax.swing.JLabel teamJLabel;
    private javax.swing.JTextField teamJTextField;
    private javax.swing.JLabel titleJLabel;
    private javax.swing.JPanel titleJPanel;
    private javax.swing.JLabel urlJLabel;
    // End of variables declaration//GEN-END:variables
}