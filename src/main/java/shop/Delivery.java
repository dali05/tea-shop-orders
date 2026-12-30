package shop;

/** SHOP-2. The delivery fee, in cents: 3.90 euros, free from 30 euros. */
public class Delivery {

    static final int FEE = 450;
    static final int FREE_FROM = 3000;

    static int fee(int totalCents) {
        // An empty basket: nothing to deliver, nothing to pay.
        if (totalCents == 0 || totalCents >= FREE_FROM) {
            return 0;
        }
        return FEE;
    }

    /** SHOP-3. From 3 boxes the delivery is free. */
    static int fee(int totalCents, int quantity) {
        if (quantity >= 3) {
            return 0;
        }
        return fee(totalCents);
    }
}
