package shop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/** The three acceptance lines of the ticket SHOP-2. */
class DeliveryTest {

    @Test
    void under30EurosTheDeliveryCosts390() {
        assertThat(Delivery.fee(2999)).isEqualTo(390);
    }

    @Test
    void from30EurosTheDeliveryIsFree() {
        assertThat(Delivery.fee(3000)).isEqualTo(0);
    }

    @Test
    void anEmptyBasketPaysNoDelivery() {
        assertThat(Delivery.fee(0)).isEqualTo(0);
    }

    @Test
    void farAbove30EurosTheDeliveryIsFree() {
        assertThat(Delivery.fee(9900)).isEqualTo(0);
    }
}

// SHOP-2: the limit is 30.00 euros
