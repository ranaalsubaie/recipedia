
package recipediaa;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import javax.imageio.ImageIO;

public class MainPage extends JFrame 
{
    

    // colors 
    private static final Color BEIGE  = Color.decode("#F4E8CB");
    private static final Color PEACH  = Color.decode("#F6894F");
    private static final Color ORANGE = Color.decode("#EB4823");
    private static final Color RED    = Color.decode("#BA202B");
    private static final Color WHITE  = Color.WHITE;

    // card list (used for search filter)
    private java.util.List<JPanel> allCards = new java.util.ArrayList<>();

    
    public MainPage() 
    {
        super("ReciPedia");
        setLayout(new BorderLayout());
        getContentPane().setBackground(BEIGE);
        //Top bar
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BEIGE);
        top.setBorder(BorderFactory.createEmptyBorder(12, 20, 30, 20));

        //logo and title
        JPanel leftTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        leftTop.setOpaque(false);

        // logo
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("logo.png"));
        Image logoScaled = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logoScaled));

        // title
        JLabel title = new JLabel("ReciPedia");
        title.setForeground(ORANGE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        leftTop.add(logoLabel);
        leftTop.add(title);
        
        // Add recipe button
        JButton addBtn = new JButton("+ Add Recipe");
        addBtn.setBackground(BEIGE);
        addBtn.setForeground(ORANGE);
        addBtn.setFont(new Font("SansSerif", Font.BOLD, 18));
        addBtn.setBorder(BorderFactory.createLineBorder(BEIGE, 30));
        //addBtn.setFocusPainted(false);


        top.add(leftTop, BorderLayout.WEST);
        top.add(addBtn, BorderLayout.EAST);
        
        // Welcome label
        // Panel to hold two labels on separate lines
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(BEIGE);

        // First label (top)
        JLabel title1 = new JLabel("Welcome to Your Recipe Book!", SwingConstants.CENTER);
        title1.setForeground(RED);
        title1.setFont(new Font("SansSerif", Font.BOLD, 24));

        // Second label (below)
        JLabel title2 = new JLabel("Add, save, and search for your recipes anytime", SwingConstants.CENTER);
        title2.setForeground(ORANGE);
        title2.setFont(new Font("SansSerif", Font.PLAIN, 18));

       // put each label in its position
       titlePanel.add(title1, BorderLayout.CENTER);
       titlePanel.add(title2, BorderLayout.SOUTH);

       // Add panel to top bar
       top.add(titlePanel, BorderLayout.SOUTH);

       //Search
        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        searchRow.setBackground(BEIGE);

        JTextField search = new JTextField("Search...");
        search.setPreferredSize(new Dimension(900, 35));//setting the search size 
        search.setBackground(RED);
        search.setForeground(WHITE);
        search.setBorder(BorderFactory.createLineBorder(RED, 2));
        searchRow.add(search);
        
        // cards grid 
        JPanel grid = new JPanel(new GridLayout(0, 4, 16, 16));
        grid.setBackground(BEIGE);
        grid.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        // Add recipe cards
        
        List<Recipe> recipes = DatabaseManager.getAllRecipes();   
        for (Recipe rec : recipes) {
            JPanel card = recipeCard(rec);
            grid.add(card);//add to  grid
            allCards.add(card); 
        }
        
        // Event handling for search filter recipes while user types in the search box
        search.addKeyListener(new KeyAdapter() {
        @Override
        public void keyReleased(KeyEvent e) {

       // get text from search field (lowercase)
        String text = search.getText().toLowerCase().trim();

        // remove all cards before adding filtered ones
        grid.removeAll();

        if (text.isEmpty()) {
            // show all recipes if search is empty
            for (JPanel card : allCards) {
                grid.add(card);//re add panels
            }
        } else {
            // show only recipes that start with what's typed
            for (JPanel card : allCards) {
                String recipeName = (String) card.getClientProperty("recipeName");//get the key value for that recpie 
                if (recipeName != null && recipeName.startsWith(text)) {
                    grid.add(card);// found card 
                }
            }
        }

        // refresh grid 
        grid.validate();
        grid.repaint();
    }
});




        // Scroll 
        JPanel gridHolder = new JPanel(new BorderLayout());
        gridHolder.setBackground(BEIGE);
        gridHolder.add(grid, BorderLayout.NORTH);

        JScrollPane scroller = new JScrollPane(gridHolder);
        scroller.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        scroller.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_ALWAYS);
        scroller.getViewport().setBackground(BEIGE);
      
        
        
//navgation to add recpiepage 
 addBtn.addActionListener(new ActionListener() 
 {
    @Override
    public void actionPerformed(ActionEvent e) {

        AddNewRecpiePage page = new AddNewRecpiePage(MainPage.this);

        MainPage.this.setEnabled(true);

        page.pack();
        page.setLocationRelativeTo(MainPage.this);
        page.setVisible(true);
    }
});





        // Center section
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(BEIGE);

        JPanel topOfCenter = new JPanel(new BorderLayout());
        topOfCenter.setBackground(BEIGE);
        topOfCenter.add(searchRow, BorderLayout.NORTH);
        center.add(topOfCenter, BorderLayout.NORTH);
        center.add(scroller, BorderLayout.CENTER);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
    }
    

    // card design
    private JPanel recipeCard(Recipe recipe)
    {
        //getters
        String name    = recipe.getName();
        String time    = recipe.getTime();
        String imgPath = recipe.getImagePath();
     
        JPanel card = new JPanel(new BorderLayout());
        // store recipe name in the card
        card.putClientProperty("recipeName", name.toLowerCase());
        
        // store the recipe object data  itself for retrieval later  
        card.putClientProperty("recipe", recipe);
        card.setBackground(PEACH);
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
         
        // Recipe image
       ImageIcon icon;
try 

{
    URL url = new URL(imgPath);
    icon = new ImageIcon(url);
} 

catch (Exception e) 

{

    icon = new ImageIcon(getClass().getResource("BrokenPhoto.png"));
}

Image scaled = icon.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);
JLabel imgLabel = new JLabel(new ImageIcon(scaled), SwingConstants.CENTER);
       

        JPanel imgBox = new JPanel(new GridBagLayout());
        imgBox.setBackground(PEACH);
        imgBox.add(imgLabel);

        // Recipe name and time
        JPanel bottom = new JPanel(new GridLayout(2, 1, 0, 4));
        bottom.setBackground(PEACH);

        JLabel nameLbl = new JLabel(name, SwingConstants.CENTER);
        nameLbl.setForeground(WHITE);
        nameLbl.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel timeLbl = new JLabel("⏱️ " + time, SwingConstants.CENTER);
        timeLbl.setForeground(WHITE);
        timeLbl.setFont(new Font("SansSerif", Font.PLAIN, 13));

        bottom.add(nameLbl);
        bottom.add(timeLbl);

        card.add(imgBox, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);
        //event handlin  open the details frame 

card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // show hand cursor

 card.addMouseListener(new MouseAdapter() 
 {
    @Override
    public void mouseClicked(MouseEvent e) {//
        Recipe r = (Recipe) card.getClientProperty("recipe");
        if (r != null) 
        {
            // Open the recipe details page with the actual recipe data
            RecipeDetails details = new RecipeDetails(MainPage.this, r);
            details.setLocationRelativeTo(null); 
            details.setVisible(true);
        }
    }
});




        return card;
    }
}