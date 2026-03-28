package recipediaa;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.MalformedURLException;
import java.net.URL;

public final class RecipeDetails extends JDialog 
{
     ImageIcon icons;

      Image scaled ;
    private static final Color COLOR_PRIMARY = Color.decode("#EB4823");
    private static final Color COLOR_DARK    = Color.decode("#BA202B");
    private static final Color COLOR_CREAM   = Color.decode("#F4E8CB");
    private static final Color COLOR_ORANGE  = Color.decode("#F6894F");
    private static final Color COLOR_TEXT    = new Color(33, 33, 33);


    private JLabel titleLabel;
    private JLabel timeLabel;
    private JLabel chipLabel;
    private JLabel heroImage;
    private JPanel ingredientsPanel;
    private JPanel instructionsPanel;
    private Recipe currentRecipe;
    private JFrame parentFrame;

    public RecipeDetails(JFrame parent, Recipe recipe)
    {

          super(parent,"Recipedia – Recipe Details ," , true);
         this.currentRecipe = recipe; 
         this.parentFrame=parent;
        DetalisDialog();
        if (recipe != null)
        {
            render(recipe);
        }
    }

    
    private void DetalisDialog() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1100, 780);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(COLOR_CREAM);
        root.setBorder(new EmptyBorder(36, 0, 36, 0));
        setContentPane(root);

        JPanel scrollHost = new JPanel();
        scrollHost.setOpaque(false);
        scrollHost.setLayout(new BoxLayout(scrollHost, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(scrollHost);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);//scroll step moves the content 16 pixels
        root.add(scroll, BorderLayout.CENTER);

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setMaximumSize(new Dimension(860, Integer.MAX_VALUE));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 0, 0, 26), 1, true),
                new EmptyBorder(20, 20, 24, 20)
        ));
        
        scrollHost.add(card);

     
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(new EmptyBorder(4, 0, 16, 0));

        JLabel back = new JLabel("←  Back to Recipes");
        back.setFont(new Font("SansSerif", Font.PLAIN, 14));
        back.setForeground(COLOR_DARK);
        back.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));//setting cursor style 
        back.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked( MouseEvent e) 
            {
              
                dispose();
            }
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        JButton editBtn = pillButton("✎  Edit", new Color(249, 228, 206), COLOR_TEXT, COLOR_ORANGE);
         actions.add(editBtn);
        editBtn.addActionListener( 
        new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e)
            {
              EditRecipeFrame editPage = new EditRecipeFrame(parentFrame, currentRecipe);
              editPage.setVisible(true);
            }
            
        }
);


  
        JButton deleteBtn = pillButton("🗑  Delete", new Color(255, 228, 228), COLOR_DARK, COLOR_DARK);
        actions.add(deleteBtn);
        deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int result = JOptionPane.showConfirmDialog(
                    RecipeDetails.this,
                    "Are you sure you want to delete this recipe?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
                );
                
                if (result == JOptionPane.YES_OPTION) {
                    boolean success = DatabaseManager.deleteRecipe(currentRecipe.getId());
                    
                    if (success) {
                        JOptionPane.showMessageDialog(
                            RecipeDetails.this,
                            "Recipe deleted successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        
                        dispose(); // Close this dialog
                        parentFrame.dispose(); // Close the parent frame
                        
                        // Open a fresh MainPage
                        MainPage newMain = new MainPage();
                        newMain.setExtendedState(JFrame.MAXIMIZED_BOTH);
                        newMain.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(
                            RecipeDetails.this,
                            "Failed to delete recipe. Please try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        });

        topBar.add(back, BorderLayout.WEST);
        topBar.add(actions, BorderLayout.EAST);

        card.add(topBar);

       
        heroImage = heroImageLabel();
        card.add(heroImage);
        card.add(Box.createVerticalStrut(18));

        titleLabel = new JLabel("Recipe title");
        titleLabel.setForeground(COLOR_TEXT);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 26));

        timeLabel = new JLabel("⏱  -- minutes");
        timeLabel.setForeground(new Color(90, 90, 90));
        timeLabel.setFont(new Font("SansSerif", Font.BOLD, 26));
        chipLabel = chip("Category");
        JPanel meta = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        meta.setOpaque(false);
        meta.add(timeLabel);
        meta.add(chipLabel);
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(titleLabel);
        header.add(Box.createVerticalStrut(6));
        header.add(meta);
        card.add(header);
        card.add(Box.createVerticalStrut(18));
        JPanel twoColumns = new JPanel(new GridLayout(1, 2, 24, 0));
        twoColumns.setOpaque(false);

        ingredientsPanel = new JPanel();
        ingredientsPanel.setOpaque(false);
        ingredientsPanel.setLayout(new BoxLayout(ingredientsPanel, BoxLayout.Y_AXIS));

        JPanel ingWrapper = new JPanel(new BorderLayout());
        ingWrapper.setOpaque(false);
        ingWrapper.add(ingredientsPanel, BorderLayout.NORTH);

        JScrollPane ingScroll = new JScrollPane(ingWrapper);
        ingScroll.setBorder(BorderFactory.createEmptyBorder());
        ingScroll.getVerticalScrollBar().setUnitIncrement(12);

        instructionsPanel = new JPanel();
        instructionsPanel.setOpaque(false);
        instructionsPanel.setLayout(new BoxLayout(instructionsPanel, BoxLayout.Y_AXIS));

        JPanel insWrapper = new JPanel(new BorderLayout());
        insWrapper.setOpaque(false);
        insWrapper.add(instructionsPanel, BorderLayout.NORTH);

        JScrollPane insScroll = new JScrollPane(insWrapper);
        insScroll.setBorder(BorderFactory.createEmptyBorder());
        insScroll.getVerticalScrollBar().setUnitIncrement(12);

        twoColumns.add(ingScroll);
        twoColumns.add(insScroll);

        card.add(twoColumns);
    }

 
    void render(Recipe r)  
    {
        if (r == null) return;

        titleLabel.setText(r.getName());
        timeLabel.setText("⏱  " + r.getTime());
        chipLabel.setText(r.getCategory());

 try {
    String imgPath = r.getImagePath();
     icons = new ImageIcon();
   
   
        // Load url
        icons = new ImageIcon(new URL(imgPath));
    
   

    scaled = icons.getImage().getScaledInstance(820, 400, Image.SCALE_SMOOTH);
    
} catch (Exception e)
{
    ImageIcon  icon = new ImageIcon(getClass().getResource("BrokenPhoto.png"));
            
    heroImage.setIcon(icon);
            
    //heroImage.setIcon(null);
    
    heroImage.setText("Failed to load image");
    
    scaled = icon.getImage().getScaledInstance(820, 400, Image.SCALE_SMOOTH);
}
   // Resize and display
   
    heroImage.setIcon(new ImageIcon(scaled));
    heroImage.setText("");
      
        ingredientsPanel.removeAll();
        ingredientsPanel.add(sectionHeader("Ingredients"));
        ingredientsPanel.add(Box.createVerticalStrut(6));
        if (r.getIngredients() != null) {
            for (String s : r.getIngredients()) {
                if (s != null && !s.trim().isEmpty()) {
                    ingredientsPanel.add(bullet(s.trim()));
                }
            }
        }

        instructionsPanel.removeAll();
        instructionsPanel.add(sectionHeader("Instructions"));
        instructionsPanel.add(Box.createVerticalStrut(6));
        if (r.getInstructions() != null) {
            int i = 1;
            for (String s : r.getInstructions()) {
                if (s != null && !s.trim().isEmpty()) {
                    instructionsPanel.add(step(i++, s.trim()));
                }
            }
        }

        ingredientsPanel.revalidate();
        ingredientsPanel.repaint();
        instructionsPanel.revalidate();
        instructionsPanel.repaint();
    }

    
    
    
    

    private JLabel heroImageLabel()
    {
        JLabel l = new JLabel("Image loading...", SwingConstants.CENTER);
        l.setOpaque(true);
        l.setBackground(new Color(255, 248, 240));
        l.setForeground(new Color(140, 90, 60));
        l.setPreferredSize(new Dimension(820, 400));
        l.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0, 30), 1, true));
        return l;
    }

    private static JLabel sectionHeader(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(COLOR_PRIMARY);
        l.setFont(l.getFont().deriveFont(Font.BOLD, 18f));
        return l;
    }

    private static JButton pillButton(String text, Color bg, Color fg, Color border) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(true);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(b.getFont().deriveFont(Font.BOLD, 13f));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border, 1, true),
                new EmptyBorder(8, 14, 8, 14)
        ));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private static JLabel chip(String text) {
        JLabel l = new JLabel(text);
        l.setOpaque(true);
        l.setBackground(COLOR_ORANGE);
        l.setForeground(Color.WHITE);
        l.setFont(l.getFont().deriveFont(Font.BOLD, 13f));
        l.setBorder(new EmptyBorder(4, 10, 4, 10));
        return l;
    }

    private static JPanel bullet(String text) {
        JPanel row = new JPanel();
        row.setOpaque(false);
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));

        JLabel dot = new JLabel("•");
        dot.setForeground(COLOR_ORANGE);
        dot.setFont(dot.getFont().deriveFont(Font.BOLD, 18f));

        JLabel lbl = new JLabel(text);
        lbl.setFont(lbl.getFont().deriveFont(Font.PLAIN, 14f));
        lbl.setForeground(new Color(60, 60, 60));

        row.add(dot);
        row.add(Box.createHorizontalStrut(6));
        row.add(lbl);
        row.setBorder(new EmptyBorder(4, 0, 0, 0));
        return row;
    }

    private static JPanel step(int n, String text) {
        JPanel row = new JPanel();
        row.setOpaque(false);
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));

        JLabel num = new JLabel(n + ".");
        num.setForeground(COLOR_ORANGE);
        num.setFont(num.getFont().deriveFont(Font.BOLD, 14f));

        JLabel lbl = new JLabel(text);
        lbl.setFont(lbl.getFont().deriveFont(Font.PLAIN, 14f));
        lbl.setForeground(new Color(60, 60, 60));

        row.add(num);
        row.add(Box.createHorizontalStrut(6));
        row.add(lbl);
        row.setBorder(new EmptyBorder(6, 0, 0, 0));
        return row;
    }
}
