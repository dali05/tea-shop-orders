package shop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/** SHOP-8: a small order always pays the delivery. */
class SmallOrderTest {

    @Test
    void oneTeaOf5EurosPaysTheDelivery() {
        assertThat(Delivery.fee(500)).isEqualTo(390);
    }
}
