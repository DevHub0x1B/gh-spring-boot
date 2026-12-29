package com.example.orders.quote;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class QuoteApiIT {

    @Autowired
    private RestTestClient client;

    @Test
    void returnsAQuoteOverHttp() {
        List<LineItem> items = List.of(new LineItem("DESK", 2, new BigDecimal("50.00")));

        client.post().uri("/api/quotes")
                .contentType(MediaType.APPLICATION_JSON)
                .body(items)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.total").isEqualTo(90.0);
    }

    @Test
    void rejectsAnEmptyOrder() {
        client.post().uri("/api/quotes")
                .contentType(MediaType.APPLICATION_JSON)
                .body(List.of())
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void reportsReadiness() {
        client.get().uri("/actuator/health/readiness")
                .exchange()
                .expectStatus().isOk();
    }
}
