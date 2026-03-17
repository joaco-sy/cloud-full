package ar.com.jconte.repartija.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import ar.com.jconte.repartija.dto.expense.ExpenseRequest;
import ar.com.jconte.repartija.dto.expense.ExpenseResponse;
import ar.com.jconte.repartija.service.ExpenseService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

class ExpenseControllerTest extends BaseControllerTest {

    @MockBean
    protected ExpenseService expenseService;

    @Test
    void test00GetAllExpenses_returnsList() throws Exception {
        ExpenseResponse resp1 = new ExpenseResponse(1, "Expense 1", null, null, null, null, null);
        ExpenseResponse resp2 = new ExpenseResponse(2, "Expense 2", null, null, null, null, null);
        when(expenseService.getAllExpenses()).thenReturn(List.of(resp1, resp2));

        mockMvc.perform(get("/api/expenses")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$", org.hamcrest.Matchers.hasSize(2))).andExpect(jsonPath("$[0].id").value(1)).andExpect(jsonPath("$[0].name").value("Expense 1")).andExpect(jsonPath("$[1].id").value(2)).andExpect(jsonPath("$[1].name").value("Expense 2"));
    }

    @Test
    void test01CreateExpense_returnsCreatedExpense() throws Exception {
        ExpenseResponse resp = new ExpenseResponse(10, "New Expense", null, null, 1, null, null);
        when(expenseService.createExpense(any(ExpenseRequest.class), any())).thenReturn(resp);

        mockMvc.perform(post("/api/expenses").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"New Expense\", \"groupId\":1}")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$.id").value(10)).andExpect(jsonPath("$.name").value("New Expense"));
    }

    @Test
    void test02CreateExpense_nameMissing_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/expenses").contentType(MediaType.APPLICATION_JSON).content("{}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("NotEmpty"));
    }

    @Test
    void test03CreateExpense_nameTooShort_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/expenses").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"A\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("Size"));
    }

    @Test
    void test04CreateExpense_nameTooLong_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/expenses").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"" + "A".repeat(101) + "\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("Size"));
    }
}
