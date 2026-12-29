package com.example.orders.quote;

import java.math.BigDecimal;

public record Quote(BigDecimal subtotal, BigDecimal discount, BigDecimal total) {
}
