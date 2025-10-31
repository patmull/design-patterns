import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Food sausageFood = new Sausage();

        sausageFood.addIngredient("Pork meat 90%");
        sausageFood.addIngredient("Pepper");
        sausageFood.addIngredient("Salt");
        sausageFood.addIngredient("Sodium nitrate");

        Food catCanFood = new CatMeatCan();
        catCanFood.addIngredient("Meat mix");
        catCanFood.addIngredient("Vitamin E");
        catCanFood.addIngredient("Vitamin D");

        ArrayList<Food> foods = new ArrayList<>();

        foods.add(sausageFood);
        foods.add(catCanFood);

        System.out.println("We manufacture these products: ");
        for (Food food : foods) {
            // food.getIngredients(); // NOTICE: We can do this, but it will be empty!
            System.out.println("Ingredients: ");
            System.out.println(food.getIngredients());

            if (food instanceof HumanFood) {
                HumanFood humanFood = (HumanFood) food;
                System.out.println("Safety measures: ");
                System.out.println(humanFood.getSafetyMeasures());
            }
        }
    }
}