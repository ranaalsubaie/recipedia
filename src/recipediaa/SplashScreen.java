package recipediaa;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class SplashScreen extends JFrame {
 
    // Same colors as MainPage  
    private static final Color BEIGE = Color.decode("#F4E8CB");
    private static final Color ORANGE = Color.decode("#EB4823");
    private static final Color RED = Color.decode("#BA202B");
    private static final Color DARK_TEXT = Color.decode("#2C1810");
    
    
    public SplashScreen() {
   
        super("Recipedia");
        
        setSize(700, 700);
        setResizable(false);
        
        // Remove title bar 
        setUndecorated(true);
        
        // Center  window on screen
        setLocationRelativeTo(null);
        
        // start bulding the ui 
        Splash();
    }
    
    private void Splash() {
        // Main panel with layout BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BEIGE);
        mainPanel.setBorder(BorderFactory.createLineBorder(ORANGE, 3));
        
        // Center panel holds logo and title
        JPanel cPanel = new JPanel();
        cPanel.setLayout(new BoxLayout(cPanel, BoxLayout.Y_AXIS));
        cPanel.setBackground(BEIGE);
        cPanel.setBorder(BorderFactory.createEmptyBorder(60, 50, 60, 50));
        
        // logo
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("logo.png"));
        Image logoScaled = logoIcon.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);//
        JLabel logoLabel = new JLabel(new ImageIcon(logoScaled));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cPanel.add(logoLabel);
        
        // add space between logo and title
        cPanel.add(Box.createVerticalStrut(30));
        
        // title - Using elegant serif font
        JLabel titleLabel = new JLabel("Recipedia");
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 48));
        titleLabel.setForeground(RED);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cPanel.add(titleLabel);
        
        // add space
        cPanel.add(Box.createVerticalStrut(15));
        
        // tagline
        JLabel taglineLabel = new JLabel("Discover, save, and cook with ease.");
        taglineLabel.setFont(new Font("Georgia", Font.ITALIC, 16));
        taglineLabel.setForeground(ORANGE);
        taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cPanel.add(taglineLabel);
        
        // Add space
        cPanel.add(Box.createVerticalStrut(25));
        
        // description part (line) 1
        JLabel descLine1 = new JLabel("Recipedia brings all your favorite recipes together in one smart place.");
        descLine1.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLine1.setForeground(DARK_TEXT);
        descLine1.setAlignmentX(Component.CENTER_ALIGNMENT);
        cPanel.add(descLine1);
        
        cPanel.add(Box.createVerticalStrut(8));
        
        // description part (line) 2
        JLabel descLine2 = new JLabel("Browse delicious dishes, explore ingredients, and enjoy a simple,");
        descLine2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLine2.setForeground(DARK_TEXT);
        descLine2.setAlignmentX(Component.CENTER_ALIGNMENT);
        cPanel.add(descLine2);
        
        cPanel.add(Box.createVerticalStrut(8));
        
        //  description part (line) 3
        JLabel descLine3 = new JLabel("organized cooking experience designed to inspire every meal.");
        descLine3.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descLine3.setForeground(DARK_TEXT);
        descLine3.setAlignmentX(Component.CENTER_ALIGNMENT);
        cPanel.add(descLine3);
        
        // add center panel to main panel
        mainPanel.add(cPanel, BorderLayout.CENTER);
        
        // add main panel to frame
        add(mainPanel);
    }
    
    /**
     *show the splash screen for 7 
     */
    public void showSplashAndStart() 
    {
    // Make splash screen visible
    setVisible(true);
    
    //  timer that waits 7 seconds 
    Timer timer = new Timer(7000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            openMainPage();
        }
    }); 
        
    // timer  run once
    timer.setRepeats(false);
    
    // start the timer
    timer.start();
}
    /*
      Close splash screen and open the main page
     */
    private void openMainPage() {
        // Close splash screen
        dispose();
        
        // Create and show main page
        MainPage mainPage = new MainPage();
        mainPage.setExtendedState(JFrame.MAXIMIZED_BOTH);
        mainPage.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainPage.setVisible(true);
    }
}