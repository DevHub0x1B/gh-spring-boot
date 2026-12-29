package com.example.orders.quote;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class QuoteService {

    private static final BigDecimal DISCOUNT_THRESHOLD = new BigDecimal("100.00");
    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.10");

    public Quote quote(List<LineItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("at least one line item is required");
        }
        BigDecimal subtotal = items.stream()
                .map(LineItem::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal discount = BigDecimal.ZERO.setScale(2);
        if (subtotal.compareTo(DISCOUNT_THRESHOLD) >= 0) {
            discount = subtotal.multiply(DISCOUNT_RATE).setScale(2, RoundingMode.HALF_UP);
        }
        return new Quote(subtotal, discount, subtotal.subtract(discount));
    }
}
