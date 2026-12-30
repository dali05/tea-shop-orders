package shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** What the customer pays, before he orders: /quote?quantity=3&unit=999 (cents). */
@RestController
public class QuoteController {

    record Quote(int total, int delivery, int toPay) {}

    /** SHOP-6. pickup=true: the customer comes to the shop, no delivery. */
    @GetMapping("/quote")
    Quote quote(@RequestParam int quantity, @RequestParam int unit,
            @RequestParam(defaultValue = "true") boolean pickup) {
        int total = Price.total(quantity, unit);
        int delivery = pickup ? 0 : Delivery.fee(total, quantity);
        return new Quote(total, delivery, total + delivery);
    }
}
