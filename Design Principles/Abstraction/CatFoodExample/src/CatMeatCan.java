import java.util.ArrayList;
import java.util.Date;

public class CatMeatCan extends CatFood {
    @Override
    public void expiration() {

    }

    @Override
    public Date getExpirationDate() {
        return new Date();
    }
}
