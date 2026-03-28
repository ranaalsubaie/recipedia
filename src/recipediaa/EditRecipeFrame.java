package recipediaa;

import java.awt.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class EditRecipeFrame extends JDialog {


private JFrame parentFrame;
private Recipe recipe;
RecipeDetails pg;

// colors
private static final Color BEIGE  = Color.decode("#F4E8CB");
private static final Color ORANGE = Color.decode("#CC4020");
private static final Color RED    = Color.decode("#BA202B");
// recipe we want to edit
private Recipe currentRecipe;
// ingredients list
private List<Ingredients> ingredientList = new ArrayList<>();
// UI components
private JPanel mainPanel = new JPanel(new BorderLayout());
private JPanel formPanel = new JPanel();
private JLabel titleLabel;
private JLabel nameLabel;
private JTextField nameField;
private JLabel categoryLabel;
private JComboBox<String> cbCategory;
private JLabel prepLabel;
private JSpinner prepSpinner;
private JLabel imgLabel;
private JTextField imgField;
private JLabel ingredientsLabel;
private JTextField ingredientNameField;
private JComboBox<Integer> quantityBox;
private JComboBox<String> measureTypeBox;
private JButton addIngredientBtn;
private JLabel addedIngredientsLabel;
private JTextArea addedIngredientsArea;
private JLabel instructionsLabel;
private JTextArea instructionsArea;
private JButton saveBtn;
private JButton cancelBtn;
private String[] categories = {"Main Dish", "Dessert", "Drinks", "Appetizer"};

public EditRecipeFrame(JFrame parent, Recipe recipe) {
super(parent, true);

this.parentFrame = parent;
this.recipe = recipe;
this.currentRecipe = recipe;

setTitle("Edit Recipe");
setSize(700, 750);
setLocationRelativeTo(null);//?
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

mainPanel.setBackground(BEIGE);
mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

titleLabel = new JLabel("Edit Recipe", SwingConstants.CENTER);
titleLabel.setFont(new Font("Helvetica Neue", Font.BOLD, 26));
titleLabel.setForeground(RED);
mainPanel.add(titleLabel, BorderLayout.NORTH);

// FORM PANEL SETUP
formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
formPanel.setBackground(BEIGE);
formPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

// NAME
nameLabel = new JLabel("Recipe name:");
nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(nameLabel);
formPanel.add(Box.createVerticalStrut(5));

nameField = new JTextField();
nameField.setMaximumSize(new Dimension(600, 30));
nameField.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(nameField);
formPanel.add(Box.createVerticalStrut(15));

// CATEGORY + PREP TIME
JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
row2.setBackground(BEIGE);
row2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
row2.setAlignmentX(Component.LEFT_ALIGNMENT);

categoryLabel = new JLabel("Category:");
cbCategory = new JComboBox<>(categories);
cbCategory.setPreferredSize(new Dimension(200, 30));

prepLabel = new JLabel("Prep time:");
prepSpinner = new JSpinner(new SpinnerNumberModel(30, 1, 300, 1));
prepSpinner.setPreferredSize(new Dimension(80, 30));

row2.add(categoryLabel);
row2.add(cbCategory);
row2.add(Box.createHorizontalStrut(30));
row2.add(prepLabel);
row2.add(prepSpinner);

formPanel.add(row2);
formPanel.add(Box.createVerticalStrut(10));

// IMAGE PATH
imgLabel = new JLabel("Image path:");
imgLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(imgLabel);
formPanel.add(Box.createVerticalStrut(5));

imgField = new JTextField();
imgField.setMaximumSize(new Dimension(600, 30));
imgField.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(imgField);
formPanel.add(Box.createVerticalStrut(15));

// INGREDIENTS
ingredientsLabel = new JLabel("Ingredients:");
ingredientsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(ingredientsLabel);
formPanel.add(Box.createVerticalStrut(5));

ingredientNameField = new JTextField(15);
quantityBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5, 10});
quantityBox.setPreferredSize(new Dimension(60, 30));
measureTypeBox = new JComboBox<>(new String[]{
"g", "kg", "cup", "1/2 cup", "1/4 cup", "tbsp", "tsp", "ml", "piece"
});
measureTypeBox.setPreferredSize(new Dimension(100, 30));

addIngredientBtn = new JButton("+");
addIngredientBtn.setPreferredSize(new Dimension(50, 30));

JPanel ingRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
ingRow.setBackground(BEIGE);
ingRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));//?
ingRow.setAlignmentX(Component.LEFT_ALIGNMENT);
ingRow.add(ingredientNameField);
ingRow.add(quantityBox);
ingRow.add(measureTypeBox);
ingRow.add(addIngredientBtn);

formPanel.add(ingRow);
formPanel.add(Box.createVerticalStrut(10));
//?
addedIngredientsArea = new JTextArea(4, 40);
addedIngredientsArea.setEditable(false);
JScrollPane ingScroll = new JScrollPane(addedIngredientsArea);
ingScroll.setMaximumSize(new Dimension(600, 100));
ingScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(ingScroll);
formPanel.add(Box.createVerticalStrut(15));

// INSTRUCTIONS
instructionsLabel = new JLabel("Instructions:");
instructionsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(instructionsLabel);
formPanel.add(Box.createVerticalStrut(5));
//?
instructionsArea = new JTextArea(6, 40);
instructionsArea.setLineWrap(true);
instructionsArea.setWrapStyleWord(true);
JScrollPane instrScroll = new JScrollPane(instructionsArea);
instrScroll.setMaximumSize(new Dimension(600, 120));
instrScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
formPanel.add(instrScroll);
formPanel.add(Box.createVerticalStrut(20));

// BUTTONS
saveBtn = new JButton("Save Changes");
cancelBtn = new JButton("Cancel");

JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
btnRow.setBackground(BEIGE);
btnRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);
btnRow.add(saveBtn);
btnRow.add(cancelBtn);

formPanel.add(btnRow);

mainPanel.add(formPanel, BorderLayout.CENTER);
add(mainPanel);

// ADD LISTENERS
addIngredientBtn.addActionListener(new AddIngredientListener());
saveBtn.addActionListener(new SaveListener());
cancelBtn.addActionListener(new ActionListener() 
{
@Override
public void actionPerformed(ActionEvent e) {
dispose();
}
});


fillFieldsFromRecipe();


fillIngredientsFromRecipe();
}

// LISTENERS

private class AddIngredientListener implements ActionListener {
@Override
public void actionPerformed(ActionEvent e) {

String name = ingredientNameField.getText().trim();
int qty = (int) quantityBox.getSelectedItem();
String unit = (String) measureTypeBox.getSelectedItem();

if (name.isEmpty()) return;

Ingredients ing = new Ingredients(name, String.valueOf(qty), unit);
ingredientList.add(ing);

addedIngredientsArea.append(qty + " " + unit + " " + name + "\n");

ingredientNameField.setText("");
quantityBox.setSelectedIndex(0);
measureTypeBox.setSelectedIndex(0);
}
}
private class SaveListener implements ActionListener {
@Override
public void actionPerformed(ActionEvent e)
{

String name = nameField.getText().trim();
if (name.isEmpty())
return;
int categoryId = getCategoryIdFromName((String) cbCategory.getSelectedItem());

int prepTime = (int) prepSpinner.getValue();

DatabaseManager.updateRecipe(
currentRecipe.getId(),
name,
categoryId,
prepTime,
imgField.getText(),
instructionsArea.getText()
);

// new ingredients, replace the old ones with the new list.
if (!ingredientList.isEmpty()) 
{
clearRecipeIngredients(currentRecipe.getId());
for (Ingredients ing : ingredientList) {
int ingId = DatabaseManager.insertIngredient(ing.getName());
DatabaseManager.insertRecipeIngredient(
currentRecipe.getId(),
ingId,
ing.getQuantity(),
ing.getMeasurementUnit()
);
}
}

JOptionPane.showMessageDialog(null, "Recipe saved Update!");
parentFrame.dispose();  // close the old page

MainPage newMain = new MainPage();  // create fresh MainPage (reloads from DB)
newMain.setExtendedState(JFrame.MAXIMIZED_BOTH);
newMain.setVisible(true);

}
}

// Fill form fields from retrieved recipe
private void fillFieldsFromRecipe() 
{
nameField.setText(currentRecipe.getName());
cbCategory.setSelectedItem(currentRecipe.getCategory());
imgField.setText(currentRecipe.getImagePath());
instructionsArea.setText(String.join("\n", currentRecipe.getInstructions()));
}

/**
*/
private void fillIngredientsFromRecipe() {
// Reset existing ingredients and text area
ingredientList.clear();
addedIngredientsArea.setText("");
// Get ingredient strings from the current recipe
String[] ingArray = currentRecipe.getIngredients();
if (ingArray == null) {
return;
}
for (String s : ingArray) {
if (s == null || s.trim().isEmpty())
{
continue;//go next ing
}

String[] parts = s.trim().split("\\s+"); 
if (parts.length >= 3) 
{

String unit = parts[parts.length - 1];
String qty = parts[parts.length - 2];
StringBuilder Ingbulid = new StringBuilder();
for (int i = 0; i < parts.length - 2; i++) 
{
if (i > 0)
    Ingbulid.append(" ");

Ingbulid.append(parts[i]);
}
String name = Ingbulid.toString();
Ingredients ing = new Ingredients(name, qty, unit);
ingredientList.add(ing);
addedIngredientsArea.append(qty + " " + unit + " " + name + "\n");
} 
else 
{
    //fallback
Ingredients ing = new Ingredients(s.trim(), "", "");
ingredientList.add(ing);
addedIngredientsArea.append(s.trim() + "\n");
}
}
}

private void clearRecipeIngredients(int recipeId) 
{
String sql = "DELETE FROM recipe_ingredient WHERE recipe_id = ?";

try (Connection c = DatabaseManager.getConnection();
PreparedStatement ps = c.prepareStatement(sql)) {

ps.setInt(1, recipeId);
ps.executeUpdate();

} catch (SQLException ex)
{
ex.printStackTrace();
}
}

private int getCategoryIdFromName(String category) 
{
switch (category) {
case "Main Dish": return 1;
case "Dessert": return 2;
case "Drinks": return 3;
case "Appetizer": return 4;
default: return 1;
}
}





}