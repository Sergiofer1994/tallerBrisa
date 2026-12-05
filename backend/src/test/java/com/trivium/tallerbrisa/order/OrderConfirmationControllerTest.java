package com.trivium.tallerbrisa.order;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "resend.api-key=",
        "resend.from="
})
class OrderConfirmationControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void reportsMissingEmailConfigurationWithoutConfirmingOrder() throws Exception {
        mockMvc.perform(post("/api/orders/demo-confirmation")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "email": "cliente@example.com",
                                  "paymentMethod": "card",
                                  "items": [{"slug": "taza-duna", "quantity": 1}]
                                }
                                """))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.message", containsString("RESEND_API_KEY")));
    }
}
