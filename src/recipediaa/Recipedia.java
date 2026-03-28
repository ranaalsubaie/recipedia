package recipediaa;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class Recipedia extends JFrame {


    private JList<Recipe> recipeList;
    private DefaultListModel<Recipe> listModel;

    public Recipedia() {
        super("Recipedia – Recipes");
        buildUI();
        loadRecipesFromDatabase();
    }

    private void buildUI() {
              MainPage m = new MainPage();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 600);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        JLabel title = new JLabel("Recipedia");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        root.add(title, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        recipeList = new JList<>(listModel);
        recipeList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        recipeList.setFont(recipeList.getFont().deriveFont(Font.PLAIN, 15f));

        recipeList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                Recipe selected = recipeList.getSelectedValue();
                if (selected != null) {
                    // افتح صفحة التفاصيل ومرر الوصفة
                    RecipeDetails details = new RecipeDetails(m ,selected);
                    details.setVisible(true);
                }
            }
        });

        JScrollPane scroll = new JScrollPane(recipeList);
        root.add(scroll, BorderLayout.CENTER);
    }

    private void loadRecipesFromDatabase() {
        List<Recipe> recipes = DatabaseManager.getAllRecipes();
        listModel.clear();
        for (Recipe r : recipes) {
            listModel.addElement(r);
        }

        if (!recipes.isEmpty()) {
            recipeList.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        // تأكدتي إن mysql-connector محطوط في Libraries
        SwingUtilities.invokeLater(() -> {
            new Recipedia().setVisible(true);
        });
    }
}
