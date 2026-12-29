package shop;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    record Order(int id, String product) {}
    record NewOrder(String product) {}

    private final JdbcClient db;

    OrderController(JdbcClient db) {
        this.db = db;
    }

    @GetMapping("/orders")
    List<Order> all() {
        return db.sql("select id, product from orders order by id")
                .query(Order.class).list();
    }

    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    Order create(@RequestBody NewOrder order) {
        return db.sql("insert into orders (product) values (:product) returning id, product")
                .param("product", order.product())
                .query(Order.class)
                .single();
    }
}
