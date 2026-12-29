package shop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PriceTest {

    @Test
    void fourTeasPayTheFullPrice() {
        assertThat(Price.total(4, 500)).isEqualTo(2000);
    }

    @Test
    void fiveTeasPayTenPercentLess() {
        assertThat(Price.total(5, 500)).isEqualTo(2250);
    }

    @Test
    void sixTeasPayTenPercentLess() {
        assertThat(Price.total(6, 500)).isEqualTo(2700);
    }

    @Test
    void halfACentIsRoundedUp() {
        // 5 x 3.33 = 16.65, less 10 % = 14.985
        assertThat(Price.total(5, 333)).isEqualTo(1499);
    }
}
