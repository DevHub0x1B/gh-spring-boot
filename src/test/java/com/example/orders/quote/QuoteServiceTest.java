package com.example.orders.quote;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class QuoteServiceTest {

    private final QuoteService service = new QuoteService();

    @Test
    void chargesFullPriceBelowTheThreshold() {
        Quote quote = service.quote(List.of(new LineItem("PEN", 3, new BigDecimal("2.50"))));

        assertEquals(new BigDecimal("7.50"), quote.subtotal());
        assertEquals(new BigDecimal("0.00"), quote.discount());
        assertEquals(new BigDecimal("7.50"), quote.total());
    }

    @Test
    void appliesTenPercentDiscountFromOneHundred() {
        Quote quote = service.quote(List.of(new LineItem("DESK", 2, new BigDecimal("50.00"))));

        assertEquals(new BigDecimal("10.00"), quote.discount());
        assertEquals(new BigDecimal("90.00"), quote.total());
    }

    @Test
    void rejectsAnEmptyOrder() {
        assertThrows(IllegalArgumentException.class, () -> service.quote(List.of()));
    }
}
