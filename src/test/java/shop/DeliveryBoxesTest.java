package shop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/** SHOP-3: the limit is 3 boxes. One test under it, one test on it. */
class DeliveryBoxesTest {

    @Test
    void twoBoxesPayTheDelivery() {
        assertThat(Delivery.fee(1000, 2)).isEqualTo(450);
    }

    @Test
    void threeBoxesHaveFreeDelivery() {
        assertThat(Delivery.fee(1000, 3)).isEqualTo(0);
    }
}
