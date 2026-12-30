package shop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * A test with a REAL PostgreSQL. Its name ends with IT: "mvnw test" does not run it,
 * "mvnw verify" does. It needs a database on localhost:5432 and the variable DB_PASSWORD.
 */
@SpringBootTest
class OrderControllerIT {

    @Autowired
    OrderController orders;

    @Test
    void anOrderThatIsCreatedIsInTheList() {
        var created = orders.create(new OrderController.NewOrder("green tea"));

        assertThat(orders.all()).contains(created);
    }
}
