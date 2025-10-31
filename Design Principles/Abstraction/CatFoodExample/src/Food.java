import java.util.ArrayList;
import java.util.Date;

public interface Food {

    Date getExpirationDate();
    void addIngredient(String ingredientName);
    ArrayList<String> getIngredients();

}
