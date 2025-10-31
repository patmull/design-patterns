package supporting_classes.meat;

import supporting_interfaces.Meat;

import java.time.LocalDateTime;
import java.util.Date;

public class Beef extends Meat {

    public Beef(int fatContentMg, Date expiration) {
        super(fatContentMg, expiration);
    }

    public Date getExpiration() {
        return super.getExpiration();
    }
}
