package ar.com.jconte.repartija.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import ar.com.jconte.repartija.dto.payment.PaymentRequest;
import ar.com.jconte.repartija.dto.payment.PaymentResponse;
import ar.com.jconte.repartija.service.PaymentService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

class PaymentControllerTest extends BaseControllerTest {

    @MockBean
    protected PaymentService paymentService;

    @Test
    void test00GetAllPayments_returnsList() throws Exception {
        PaymentResponse resp1 = new PaymentResponse(1, 100.0, 1, 11, null, null);
        PaymentResponse resp2 = new PaymentResponse(2, 200.0, 2, 22, null, null);
        when(paymentService.getAllPayments()).thenReturn(List.of(resp1, resp2));

        mockMvc.perform(get("/api/payments")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$", org.hamcrest.Matchers.hasSize(2))).andExpect(jsonPath("$[0].id").value(1)).andExpect(jsonPath("$[0].amount").value(100.0)).andExpect(jsonPath("$[0].creditorId").value(1)).andExpect(jsonPath("$[0].expenseId").value(11)).andExpect(jsonPath("$[1].id").value(2)).andExpect(jsonPath("$[1].amount").value(200.0)).andExpect(jsonPath("$[1].creditorId").value(2)).andExpect(jsonPath("$[1].expenseId").value(22));
    }

    @Test
    void test01CreatePayment_returnsCreatedPayment() throws Exception {
        PaymentResponse resp = new PaymentResponse(10, 150.0, 3, 5, null, null);
        when(paymentService.createPayment(any(PaymentRequest.class), any())).thenReturn(resp);

        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":150.0,\"creditorId\":3,\"expenseId\":5}")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$.id").value(10)).andExpect(jsonPath("$.amount").value(150.0)).andExpect(jsonPath("$.creditorId").value(3)).andExpect(jsonPath("$.expenseId").value(5));
    }

    @Test
    void test02CreatePayment_amountMissing_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"creditorId\":1}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.amount.code").value("NotNull"));
    }

    @Test
    void test03CreatePayment_creditorIdMissing_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":100.0}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.creditorId.code").value("NotNull"));
    }

    @Test
    void test04CreatePayment_expenseIdMissing_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":100.0,\"creditorId\":1}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.expenseId.code").value("NotNull"));
    }

    @Test
    void test05CreatePayment_amountNotPositive_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":-10,\"creditorId\":1}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.amount.code").value("Positive"));
    }

    @Test
    void test06CreatePayment_amountNotNumber_returnsParseError() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":\"abc\",\"creditorId\":1}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.body.code").value("INVALID_JSON"));
    }

    @Test
    void test07CreatePayment_creditorIdNotNumber_returnsParseError() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":100.0,\"creditorId\":\"abc\",\"expenseId\":1}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.body.code").value("INVALID_JSON"));
    }

    @Test
    void test08CreatePayment_expenseIdNotNumber_returnsParseError() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("{\"amount\":100.0,\"creditorId\":1,\"expenseId\":\"abc\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.body.code").value("INVALID_JSON"));
    }
}
