import supporting_classes.meat.Beef;
import supporting_classes.meat.Turkey;
import supporting_classes.cheese.Jack;
import supporting_classes.cheese.Cheddar;
import supporting_interfaces.Cheese;
import supporting_interfaces.Meat;

import java.util.Date;

public class Burger {

    boolean isBunUsed;
    boolean isSaladUsed;
    Meat meat;
    Cheese cheese;

    public Burger addBun() {
        this.isBunUsed = true;
        return this;
    }

    public Burger addSalad() {
        this.isSaladUsed = true;
        return this;
    }

    public Burger addMeat(String meatType) throws Exception {
        if (meatType.equals("beef")) {
            this.meat = new Beef(30, new Date(2025,12,11));
        } else if (meatType.equals("turkey")) {
            this.meat = new Turkey(10, new Date(2025,11,11));
        } else {
            throw new Exception("Unsupported meat type.");
        }

        return this;
    }

    public Burger addCheese(String cheeseType) throws Exception {
        if (cheeseType.equals("cheddar")) {
            this.cheese = new Cheddar(35,20, new Date(2026,12,11));
        } else if (cheeseType.equals("jack")) {
            this.cheese = new Jack(35,30, new Date(2026,12,11));
        } else {
            throw new Exception("Unsupported cheese type");
        }

        return this;
    }

    @Override
    public String toString() {
        return "Burger{" +
                "isBunUsed=" + isBunUsed +
                ", isSaladUsed=" + isSaladUsed +
                ", meat=" + meat +
                ", cheese=" + cheese +
                '}';
    }
}
