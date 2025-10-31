import java.util.ArrayList;

public abstract class CatFood implements Food {

    ArrayList<String> catFoodIngredients;

    CatFood() {
        this.catFoodIngredients = new ArrayList<>();
    }

    void expiration() {

    }

    public void addIngredient(String ingredientName) {
        catFoodIngredients.add(ingredientName);
    }

    public ArrayList<String> getIngredients() {
        return this.catFoodIngredients;
    }
}
