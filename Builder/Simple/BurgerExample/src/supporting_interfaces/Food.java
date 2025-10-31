package supporting_interfaces;

import java.time.LocalDateTime;
import java.util.Date;

public abstract class Food {

    Date expiration;

    Food(Date expiration) {
        this.expiration = expiration;
    }

    protected Date getExpiration() {
        return this.expiration;
    }

    // protected abstract void printInfo();

}
