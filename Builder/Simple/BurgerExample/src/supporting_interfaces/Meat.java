package supporting_interfaces;

import java.util.Date;

public abstract class Meat extends Food {

    protected int fatContentMg; // NOTICE: try to comment out the protected... the default won't allow the access from children

    public Meat(int fatContentMg, Date expiration) {
        super(expiration);
        this.fatContentMg = fatContentMg;
    }

    @Override
    public String toString() {
        return "Meat{" +
                "fatContentMg=" + fatContentMg +
                ", expiration=" + expiration +
                '}';
    }
}
