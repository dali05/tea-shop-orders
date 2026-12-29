package shop;

/** The price of an order, in cents. 5 teas or more: 10 % less. */
public class Price {

    static final int MANY = 5;

    static int total(int quantity, int unitCents) {
        int total = quantity * unitCents;
        if (quantity >= MANY) {
            return Rounding.percent(total, 90);
        }
        return total;
    }
}
