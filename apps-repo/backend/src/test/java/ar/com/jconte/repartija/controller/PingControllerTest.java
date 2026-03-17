package ar.com.jconte.repartija.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

class PingControllerTest extends BaseControllerTest {

    @Test
    void pingEndpointReturnsPong() throws Exception {
        mockMvc.perform(get("/api/ping")).andExpect(status().isOk()).andExpect(content().string("pong"));
    }
}
