package supporting_interfaces;

import java.util.Date;

public abstract class Cheese extends Food {
    protected int fatContentMg; // NOTICE: try to comment out the protected... the default won't allow the access from children
    protected int carbContentMg;

    public Cheese(int fatContentMg, int carbContentMg, Date expiration) {
        super(expiration);
        this.fatContentMg = fatContentMg;
        this.carbContentMg = carbContentMg;
    }

    @Override
    public String toString() {
        return "Cheese{" +
                "fatContentMg=" + fatContentMg +
                ", carbContentMg=" + carbContentMg +
                ", expiration=" + expiration +
                '}';
    }
}
