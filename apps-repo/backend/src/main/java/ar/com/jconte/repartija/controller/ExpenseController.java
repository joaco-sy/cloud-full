package ar.com.jconte.repartija.controller;

import ar.com.jconte.repartija.dto.expense.ExpenseResponse;
import ar.com.jconte.repartija.dto.payment.PaymentRequest;
import ar.com.jconte.repartija.dto.payment.PaymentResponse;
import ar.com.jconte.repartija.model.manager.group.Expense;
import ar.com.jconte.repartija.service.ExpenseService;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import ar.com.jconte.repartija.utils.Messages;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController extends BaseController {
    @Autowired
    private ExpenseService expenseService;

    @Operation(summary = Messages.EXPENSE_GET_ALL_SUMMARY, description = Messages.EXPENSE_GET_ALL)
    @GetMapping
    public List<ExpenseResponse> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    @Operation(summary = Messages.EXPENSE_GET_BY_ID_SUMMARY, description = Messages.EXPENSE_GET_BY_ID)
    @GetMapping("/{id}")
    public ResponseEntity<?> getExpenseById(@PathVariable Integer id) {
        Expense expense = expenseService.findById(id);
        return ResponseEntity.ok(expense);
    }

    @Operation(summary = Messages.EXPENSE_CREATE_PAYMENT_SUMMARY, description = Messages.EXPENSE_CREATE_PAYMENT)
    @PostMapping("/{expenseId}/payments")
    public ResponseEntity<PaymentResponse> createPayment(
                                                         @PathVariable Integer expenseId, @RequestBody @Valid PaymentRequest paymentRequest) {
        PaymentResponse response = expenseService.createPayment(paymentRequest, expenseId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Actualizar pago en gasto", description = "Actualiza un pago existente asociado a un gasto.")
    @PutMapping("/{expenseId}/payments/{paymentId}")
    public ResponseEntity<PaymentResponse> updatePayment(
            @PathVariable Integer expenseId,
            @PathVariable Integer paymentId,
            @RequestBody @Valid PaymentRequest paymentRequest) {
        PaymentResponse response = expenseService.updatePayment(paymentRequest, expenseId, paymentId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = Messages.EXPENSE_GET_PAYMENTS_SUMMARY, description = Messages.EXPENSE_GET_PAYMENTS)
    @GetMapping("/{expenseId}/payments")
    public ResponseEntity<?> getPaymentsByExpense(@PathVariable Integer expenseId) {
        return ResponseEntity.ok(expenseService.getPaymentsByExpense(expenseId));
    }

    @Operation(summary = Messages.EXPENSE_DELETE_PAYMENT_SUMMARY, description = Messages.EXPENSE_DELETE_PAYMENT)
    @DeleteMapping("/{expenseId}/payments/{paymentId}")
    public ResponseEntity<Void> deletePayment(
                                              @PathVariable Integer expenseId, @PathVariable Integer paymentId) {
        expenseService.deletePayment(expenseId, paymentId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{expenseId}/debtors")
    public ResponseEntity<?> getDebtorsOfExpense(@PathVariable Integer expenseId) {
        return ResponseEntity.ok(expenseService.getDebtorsOfExpense(expenseId));
    }

    @PutMapping("/{expenseId}/debtors/{userId}")
    public ResponseEntity<?> addDebtorToExpense(@PathVariable Integer expenseId, @PathVariable Integer userId) {
        expenseService.addDebtorToExpense(expenseId, userId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{expenseId}/debtors/{userId}")
    public ResponseEntity<?> removeDebtorFromExpense(@PathVariable Integer expenseId, @PathVariable Integer userId) {
        expenseService.removeDebtorFromExpense(expenseId, userId);
        return ResponseEntity.ok().build();
    }
}
