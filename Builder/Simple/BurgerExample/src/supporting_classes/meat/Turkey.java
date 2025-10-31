package supporting_classes.meat;

import supporting_interfaces.Meat;

import java.time.LocalDateTime;
import java.util.Date;

public class Turkey extends Meat {
    public Turkey(int fatContentMg, Date expiration) {
        super(fatContentMg, expiration);
    }
}
