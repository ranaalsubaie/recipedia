package recipediaa;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;

public class AddNewRecpiePage extends JDialog 
{
JFrame paarnt;
    // Main panel
    JPanel mainPanel = new JPanel(new BorderLayout());
    ImageIcon chefIcon = new ImageIcon(AddNewRecpiePage.class.getResource("cheffIcon.png"));
    ImageIcon addIcon = new ImageIcon(AddNewRecpiePage.class.getResource("addIcon.png"));

    // list of added ingredients
    private java.util.List<Ingredients> ingredientList = new ArrayList<>();

    // textArea to show added ingredients
    private JTextArea addedIngredientsArea = new JTextArea(4, 40);

    Image scaledcheff = chefIcon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
    Icon icn = new ImageIcon(scaledcheff);

    // Main form panel
    JPanel formPanel = new JPanel();

    private JLabel instructionLabel;
    private JTextArea textArea;

    JButton addIngredientBtn = new JButton("", addIcon);
    JButton addRecipeBtn = new JButton("Add Recipe");

    JLabel title = new JLabel("Add New Recipe", SwingConstants.CENTER);

    JLabel nameLabel = new JLabel("Recipe name:", SwingConstants.LEFT);
    JTextField nameField = new JTextField("Enter recipe name...", 30);

    JLabel categoryLabel = new JLabel("Category:");
    JLabel prepLabel = new JLabel("Prep time (Minutes):", icn, SwingConstants.LEFT);

    String[] categories = {"List:", "Main Dish", "Dessert", "Drinks", "Appetizer"};
    JComboBox<String> cbCategory = new JComboBox<>(categories);

    JSpinner prepSpinner = new JSpinner(new SpinnerNumberModel(30, 1, 300, 1));

    JLabel imgLabel = new JLabel("Img URL:");
    JTextField imgField = new JTextField("https://example.com/image.jpg", 30);

    JLabel ingredientsLabel = new JLabel("Ingredients:");
    JTextField nameOfIngredientsField = new JTextField("name", 15);
    JComboBox<String> quantityBox = new JComboBox<>(new String[]{
        "1", "2", "3", "4", "5", "10",
        "1/2", "1/4", "1/3", "3/4"
    });
    JComboBox<String> measureType = new JComboBox<>(new String[]{ "g", "kg", "cup", "tbsp", "tsp", "ml", "piece"});

    public AddNewRecpiePage(JFrame parent) { //
        super(parent, "Add New Recipe", true);
        this.paarnt = parent;

        setLayout(new FlowLayout());

        mainPanel.setBackground(new Color(250, 235, 200));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Title
        title.setFont(new Font("Helvetica Neue", Font.BOLD, 30));
        title.setForeground(new Color(204, 64, 32));
        mainPanel.add(title, BorderLayout.NORTH);

        // Panel layout setup
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(new Color(250, 235, 200));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // ROW 1  Name
        JPanel row1 = new JPanel(new BorderLayout(10, 5));
        row1.setBackground(new Color(250, 235, 200));
        row1.add(nameLabel, BorderLayout.NORTH);
        nameField.setPreferredSize(new Dimension(500, 35)); //
        row1.add(nameField, BorderLayout.CENTER);
        formPanel.add(row1);
        formPanel.add(Box.createVerticalStrut(15));

        // ROW 2 Category + Prep Time
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        row2.setBackground(new Color(250, 235, 200));

        JPanel categoryColumn = new JPanel(new BorderLayout(5, 5));
        categoryColumn.setBackground(new Color(250, 235, 200));
        categoryColumn.add(categoryLabel, BorderLayout.NORTH);
        cbCategory.setPreferredSize(new Dimension(200, 30));
        categoryColumn.add(cbCategory);

        JPanel prepColumn = new JPanel(new BorderLayout(5, 5));
        prepColumn.setBackground(new Color(250, 235, 200));
        prepColumn.add(prepLabel, BorderLayout.NORTH);
        prepSpinner.setPreferredSize(new Dimension(150, 30));
        prepColumn.add(prepSpinner);

        row2.add(categoryColumn);
        row2.add(prepColumn);
        formPanel.add(row2);
        formPanel.add(Box.createVerticalStrut(15));

        // ROW 3 Image URL
        JPanel row3 = new JPanel(new BorderLayout(10, 5));
        row3.setBackground(new Color(250, 235, 200));
        row3.add(imgLabel, BorderLayout.NORTH);
        imgField.setPreferredSize(new Dimension(500, 35)); //  
        row3.add(imgField, BorderLayout.CENTER);
        formPanel.add(row3);
        formPanel.add(Box.createVerticalStrut(15));

        // ROW 4 Ingredient input
        JPanel row4 = new JPanel(new BorderLayout(10, 5));
        row4.setBackground(new Color(250, 235, 200));
        row4.add(ingredientsLabel, BorderLayout.NORTH);

        JPanel ingInputs = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        ingInputs.setBackground(new Color(250, 235, 200));
        
        // set heights for all ingredient input components
        nameOfIngredientsField.setPreferredSize(new Dimension(200, 30)); 
        quantityBox.setPreferredSize(new Dimension(100, 30)); 
        measureType.setPreferredSize(new Dimension(100, 30)); 
        addIngredientBtn.setPreferredSize(new Dimension(50, 30));
        
        ingInputs.add(nameOfIngredientsField);
        ingInputs.add(quantityBox);
        ingInputs.add(measureType);
        ingInputs.add(addIngredientBtn);

        row4.add(ingInputs, BorderLayout.CENTER);
        formPanel.add(row4);
        formPanel.add(Box.createVerticalStrut(10));

       
        JPanel row4b = new JPanel(new BorderLayout(10, 5));
        row4b.setBackground(new Color(250, 235, 200));

        // Added ingredients display not editable just for adding
        JLabel addedIngLabel = new JLabel("Added Ingredients:");
        addedIngredientsArea.setEditable(false);
        addedIngredientsArea.setBackground(new Color(255, 250, 240));
        addedIngredientsArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Add label to NORTH, scroll pane to CENTER (like all other rows)
        row4b.add(addedIngLabel, BorderLayout.NORTH);
        row4b.add(new JScrollPane(addedIngredientsArea), BorderLayout.CENTER);

        // Add the complete row panel to form
        formPanel.add(row4b);
        formPanel.add(Box.createVerticalStrut(15));

        // ROW 5 — Instructions
        JPanel row5 = new JPanel(new BorderLayout(10, 5));
        row5.setBackground(new Color(250, 235, 200));

        instructionLabel = new JLabel("Enter your Recipe Instructions:");
        textArea = new JTextArea(5, 40);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        row5.add(instructionLabel, BorderLayout.NORTH);
        row5.add(new JScrollPane(textArea), BorderLayout.CENTER);
        formPanel.add(row5);
        formPanel.add(Box.createVerticalStrut(15));

        // ROW 6 — Add Recipe Button
        JPanel row6 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        row6.setBackground(new Color(250, 235, 200));

        addRecipeBtn.setFont(new Font("Helvetica Neue", Font.BOLD, 16));
        addRecipeBtn.setBackground(new Color(204, 64, 32));
        addRecipeBtn.setForeground(Color.RED);
        addRecipeBtn.setPreferredSize(new Dimension(150, 40));

        row6.add(addRecipeBtn);
        formPanel.add(row6);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        add(mainPanel);

        // Register listeners
        addIngredientBtn.addActionListener(new AddIngredientListener());
        addRecipeBtn.addActionListener(new AddRecipeListener());
    }

    // ADD INGREDIENT BUTTON HANDLER LOGIC
    class AddIngredientListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameOfIngredientsField.getText().trim();

            Object selected = quantityBox.getSelectedItem();
            int qty = Integer.parseInt(selected.toString().trim());

            String unit = measureType.getSelectedItem().toString();

            Ingredients ing = new Ingredients(name, String.valueOf(qty), unit);
            ingredientList.add(ing);

            addedIngredientsArea.append(qty + " " + unit + " " + name + "\n");//formaring

            nameOfIngredientsField.setText("");
            quantityBox.setSelectedIndex(0);//
            measureType.setSelectedIndex(0);//
        }
    }
    // ADD RECIPE BUTTON HANDLER (ADDING TO OUR DB)
    class AddRecipeListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // getting from user
            String recipeName = nameField.getText();
            String category = (String) cbCategory.getSelectedItem();
            int prepTime = (int) prepSpinner.getValue();
            String imgUrl = imgField.getText();
            String instructions = textArea.getText();

            int categoryId = getCategoryIdFromName(category); 

            // insert recipe to db
            int recipeId = DatabaseManager.insertRecipe(recipeName, categoryId, prepTime, imgUrl, instructions);

            if (recipeId == -1) 
            {
                JOptionPane.showMessageDialog(null, "Error inserting recipe!");
                return;
            }

           
            for (Ingredients ing : ingredientList) 
            {

                int ingId = DatabaseManager.insertIngredient(ing.getName());

                DatabaseManager.insertRecipeIngredient(
                        recipeId,
                        ingId,
                        ing.getQuantity(),
                        ing.getMeasurementUnit()
                );
            }

            JOptionPane.showMessageDialog(null, "Recipe saved successfully!");

            // go back to main page
            
          paarnt.dispose();  // close the old MainPage
        
        MainPage newMain = new MainPage();  // create fresh MainPage (reloads from DB)
        newMain.setExtendedState(JFrame.MAXIMIZED_BOTH);
        newMain.setVisible(true);
        
        dispose();  // close this dialog
        }
    }

    // convert category name to id (foreign key)
    private int getCategoryIdFromName(String category) {
        switch (category) {
            case "Main Dish": return 1;
            case "Dessert": return 2;
            case "Drinks": return 3;
            case "Appetizer": return 4;
            default: return 1;
        }
    }
}