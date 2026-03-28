package recipediaa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager 
{   
private static final String URL = "jdbc:mysql://localhost:3306/ReciPediaa?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASS = "your_password_here";

    public static Connection getConnection() 
            throws SQLException 
    {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static List<Recipe> getAllRecipes() //susu
    {
  
        List<Recipe> list = new ArrayList<>();

  String sql =
        "SELECT r.recipe_id AS id, " +
        "       r.name, " +
        "       c.category_name AS category, " +
        "       r.prep_time AS time_needed, " +
        "       r.image_path, " +
        "       r.instructions, " +
        "       GROUP_CONCAT(CONCAT(i.ingredient_name, ' ', COALESCE(ri.amount,''), ' ', COALESCE(ri.unit,'')) SEPARATOR '\\n') AS ingredients " +
        "FROM recipe r " +
        "LEFT JOIN category c ON r.category_id = c.category_id " +
        "LEFT JOIN recipe_ingredient ri ON r.recipe_id = ri.recipe_id " +
        "LEFT JOIN ingredient i ON ri.ingredient_id = i.ingredient_id " +
        "GROUP BY r.recipe_id";//all


      
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        conn = getConnection();
        ps = conn.prepareStatement(sql);
        rs = ps.executeQuery();

        while (rs.next()) {
            int id          = rs.getInt("id");
            String name     = rs.getString("name");
            String category = rs.getString("category");
            String time     = rs.getString("time_needed");
            String image    = rs.getString("image_path");
            String ingText  = rs.getString("ingredients");
            String insText  = rs.getString("instructions");

            String[] ingredients  = splitLines(ingText);
            String[] instructions = splitLines(insText);

            Recipe r = new Recipe(id, name, category, time, image, ingredients, instructions);
            list.add(r);
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
    } finally {
        try {
            if (rs != null) rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (ps != null) ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
        return list;
    }
//
    private static String[] splitLines(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new String[0];
        }

        return text.split("\\r?\\n");
    }
    
public static int insertRecipe(String name, int categoryId, int prepTime,
                               String imagePath, String instructions) {//rana

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet keys = null;

    int newId = -1;
    String sql = "INSERT INTO recipe (name, category_id, prep_time, image_path, instructions) " +
                 "VALUES (?, ?, ?, ?, ?)";

    try {
     
        conn = getConnection();
       // System.out.println(" Connection successful");

        ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, name);
        ps.setInt(2, categoryId);
        ps.setInt(3, prepTime);
        ps.setString(4, imagePath);
        ps.setString(5, instructions);

       
        
        int rows = ps.executeUpdate();
        //System.out.println("Rows inserted: " + rows);

        if (rows > 0) 
        {
            keys = ps.getGeneratedKeys();
            if (keys.next()) {
                newId = keys.getInt(1);
               // System.out.println(" ID: " + newId);
            }
        }

    }
    catch (SQLException ex) 
    {
        
      
        ex.printStackTrace();

    }
    finally 
    {
        try { if (keys != null) 
            keys.close(); 
        } 
        catch (Exception e)
        { e.printStackTrace();
        }
        try
        { if (ps != null) 
            ps.close();
        } 
        catch (Exception e) 
        { e.printStackTrace();
        }
        try { 
            if (conn != null) 
                conn.close(); 
        } 
        catch (Exception e)
        { e.printStackTrace();
        }
    }

    return newId;
}


public static int insertIngredient(String ingredientName) 
{//rana 
    int id = -1;

    String sql = "INSERT INTO ingredient (ingredient_name) VALUES (?)";

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet keys = null;

    try 
    {
        conn = getConnection();
        ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, ingredientName);

        ps.executeUpdate();

        keys = ps.getGeneratedKeys();
        if (keys.next()) 
        {
            id = keys.getInt(1);
        }

    } 
    catch (SQLException ex)
    {
        // ingredient exists  
        id = getIngredientId(ingredientName);
    } 
    finally 
    {
          try 
          { if (keys != null)
              keys.close(); 
          }
        catch (Exception e)
        {
             e.printStackTrace();
        }
        try 
        { 
            if (ps != null) 
                ps.close();
        } 
        catch (Exception e) 
        {
             e.printStackTrace();
        }
        try
        { 
            if (conn != null) conn.close(); 
        } 
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    
    
    
    

    return id;
}

//rana 
public static void insertRecipeIngredient(int recipeId, int ingredientId,
                                          String amount, String unit) {

    String sql = "INSERT INTO recipe_ingredient (recipe_id, ingredient_id, amount, unit) " +
                 "VALUES (?, ?, ?, ?)";

    Connection conn = null;
    PreparedStatement ps = null;

    try {
        conn = getConnection();
        ps = conn.prepareStatement(sql);

        ps.setInt(1, recipeId);
        ps.setInt(2, ingredientId);
        ps.setString(3, amount);
        ps.setString(4, unit);

         int row =ps.executeUpdate();
        if(row>0)
        {
            System.out.println("succeededd");
        }

    } catch (SQLException ex) {
        System.out.println("error inserting  ingredient: " + ex.getMessage());
    } 
    finally 
    {
             try 
             { 
                 if (ps != null) 
                     ps.close(); 
             } 
        catch (Exception e) 
        {
             e.printStackTrace();
        }
        try {
            if (conn != null) conn.close();
        } 
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}

public static boolean updateRecipe(int id, String name, int categoryId,
                                   int prepTime, String imagePath, String instructions) {
//gh
    String sql = "UPDATE recipe SET name = ?, category_id = ?, prep_time = ?, " +
                 "image_path = ?, instructions = ? WHERE recipe_id = ?";

    Connection conn = null;
    PreparedStatement ps = null;
    boolean success = false;

    try {
        conn = getConnection();
        ps = conn.prepareStatement(sql);

        ps.setString(1, name);
        ps.setInt(2, categoryId);
        ps.setInt(3, prepTime);
        ps.setString(4, imagePath);
        ps.setString(5, instructions);
        ps.setInt(6, id);

        int rows = ps.executeUpdate();
 // retun effected row
     if ( rows > 0)
     {
         success=true;
         System.out.println("Operation succeeded");
}
      
    } 
    catch (SQLException ex) 
    {
       
      System.out.println("Error updating recipe: " + ex.getMessage());
    } finally 
    {
         try { 
                if (ps != null) 
                    ps.close();
            } 
        catch (Exception e) {
             e.printStackTrace();
        }
        try 
        { 
            if (conn != null) conn.close(); }
        
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    return success;
}
public static int getIngredientId(String ingredientName) {
//gh
    String sql = "SELECT ingredient_id FROM ingredient WHERE ingredient_name = ?";

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    try {
        conn = getConnection();
        ps = conn.prepareStatement(sql);
        ps.setString(1, ingredientName);

        rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("ingredient_id");
        }

    } catch (SQLException ex)
    {
        System.out.println("Error fetching ingredient ID: " + ex.getMessage());
    } finally 
    {
        try { 
            if (rs != null) 
        {
                    rs.close(); 
         }
        }
        catch (Exception e) {
          e.printStackTrace();
        }
       try 
       { 
                if (ps != null)
                {
                    ps.close();
                }
       } 
        catch (Exception e) 
        {
             e.printStackTrace();
        }
        try 
        { 
            if (conn != null)
            {
               conn.close();
            } 
        }
        
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    return -1; // Not found
}



// Delete all ingredients for a recipe
public static void deleteRecipeIngredients(int recipeId) {
  //iqbal  
    String sql = "DELETE FROM recipe_ingredient WHERE recipe_id = ?";
    
    Connection conn = null;
    PreparedStatement ps = null;

    try {
        conn = getConnection();
        ps = conn.prepareStatement(sql);
        
        ps.setInt(1, recipeId);
        ps.executeUpdate();   

    } catch (SQLException ex) {
        System.out.println("Error deleting recipe ingredients: " + ex.getMessage());
    } finally
    {
        try 
        { if (ps != null)
            ps.close(); 
        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
        try 
        { 
            if (conn != null) 
                conn.close();
        }
        catch (Exception e) 
        {e.printStackTrace()
                ;}
    }
}

  //iqbal  
public static boolean deleteRecipe(int recipeId) {
    String sql = "DELETE FROM recipe WHERE recipe_id = ?";
    boolean success = false;

    try (Connection conn = getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, recipeId);
        int rows = ps.executeUpdate();
        
        success = (rows > 0);
        
        if (success) {
            System.out.println("Recipe deleted successfully!");
        }
        
    } catch (SQLException ex) {
        System.out.println("Error deleting recipe: " + ex.getMessage());
        ex.printStackTrace();
    }

    return success;
}
    
}
