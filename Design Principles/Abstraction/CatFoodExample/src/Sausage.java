import java.util.ArrayList;
import java.util.Date;

public class Sausage extends HumanFood {

    @Override
    public String getSafetyMeasures() {
        return "Consume right after opening the package and put under temperature before consuming.";
    }

    @Override
    public Date getExpirationDate() {
        return new Date();
    }
}
