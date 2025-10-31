package supporting_classes.cheese;

import supporting_interfaces.Cheese;

import java.util.Date;

public class Cheddar extends Cheese {
    public Cheddar(int fatContentMg, int carbContentMg, Date date) {
        super(fatContentMg, carbContentMg, date);
    }
    /*
    public Cheddar(int fatContentMg, int carbContentMg) {
        this.fatContentMg = fatContentMg;
        this.carbContentMg = carbContentMg;
    }

     */
}
