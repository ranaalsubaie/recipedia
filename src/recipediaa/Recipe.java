package recipediaa;

public class Recipe {

    private int id;
    private String name;
    private String category;
    private String time;          
    private String imagePath;    
    private String[] ingredients; 
    private String[] instructions;

    public Recipe(int id,
                  String name,
                  String category,
                  String time,
                  String imagePath,
                  String[] ingredients,
                  String[] instructions) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.time = time;
        this.imagePath = imagePath;
        this.ingredients = ingredients;
        this.instructions = instructions;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getTime() {
        return time;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String[] getIngredients() {
        return ingredients;
    }

    public String[] getInstructions() {
        return instructions;
    }

    @Override
    public String toString() {
       
        return name;
    }
}
