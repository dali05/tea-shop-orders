package shop;

/** SHOP-12. Gift boxes, prices in cents: from 3 boxes, 10 % less. */
public class Gift {

    static final int MANY = 3;

    static int total(int boxes, int unitCents) {
        int total = boxes * unitCents;
        if (boxes >= MANY) {
            return Rounding.percent(total, 90);
        }
        return total;
    }
}
