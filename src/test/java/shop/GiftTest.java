package shop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class GiftTest {

    @Test
    void twoBoxesPayTheFullPrice() {
        assertThat(Gift.total(2, 1000)).isEqualTo(2000);
    }

    @Test
    void threeBoxesPayTenPercentLess() {
        assertThat(Gift.total(3, 1000)).isEqualTo(2700);
    }

    @Test
    void fourBoxesPayTenPercentLess() {
        assertThat(Gift.total(4, 1000)).isEqualTo(3600);
    }
}
