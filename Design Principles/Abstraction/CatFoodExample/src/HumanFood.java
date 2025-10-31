import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Date;

public abstract class HumanFood implements Food {

    private ArrayList<String> humanFoodIngredients;

    HumanFood() {
        this.humanFoodIngredients = new ArrayList<>();
    }


    public abstract String getSafetyMeasures();

    @Override
    public Date getExpirationDate() {
        return null;
    }

    @Override
    public void addIngredient(String ingredientName) {
        this.humanFoodIngredients.add(ingredientName);
    }

    @Override
    public ArrayList<String> getIngredients() {
        return this.humanFoodIngredients;
    }
}
