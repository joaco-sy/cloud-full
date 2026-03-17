package ar.com.jconte.repartija.service;

import static ar.com.jconte.repartija.service.ServiceMocks.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import ar.com.jconte.repartija.dto.payment.PaymentRequest;
import ar.com.jconte.repartija.dto.payment.PaymentResponse;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.Expense;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import ar.com.jconte.repartija.repository.PaymentRepository;
import ar.com.jconte.repartija.service.errors.ExpenseNotFoundException;
import ar.com.jconte.repartija.service.errors.UserNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {
    @Mock
    private UserService userService;
    @Mock
    private ExpenseService expenseService;
    @Mock
    private PaymentRepository paymentRepository;
    @InjectMocks
    private PaymentService paymentService;

    @Test
    void test00_createPayment_successful() {
        User user = new User() {
            {
                setId(1);
            }
        };
        Expense expense = new Expense() {
            {
                setId(1);
            }
        };
        PaymentRequest request = new PaymentRequest();
        request.setAmount(150.0);
        request.setCreditorId(1);
        mockUserFound(userService, 1, user);
        mockExpenseFound(expenseService, 1, expense);
        when(paymentRepository.save(any(Payment.class))).thenAnswer(invocation -> {
            Payment payment = invocation.getArgument(0);
            payment.setExpense(expense);
            return payment;
        });
        PaymentResponse result = paymentService.createPayment(request, expense);
        assertEquals(150.0, result.getAmount());
        assertEquals(1, result.getCreditorId());
        assertEquals(1, result.getExpenseId());
    }

    @Test
    void test01_createPayment_throwsUserNotFoundException_whenCreditorDoesNotExist() {
        PaymentRequest request = new PaymentRequest();
        request.setAmount(100.0);
        request.setCreditorId(99);
        Expense expense = new Expense();
        expense.setId(1);
        mockUserNotFound(userService, 99);
        assertThrows(UserNotFoundException.class, () -> paymentService.createPayment(request, expense));
    }

    @Test
    void test02_createPayment_throwsExpenseNotFoundException_whenExpenseDoesNotExist() {
        User user = new User() {
            {
                setId(1);
            }
        };
        PaymentRequest request = new PaymentRequest();
        request.setAmount(150.0);
        request.setCreditorId(1);
        Expense expense = new Expense();
        expense.setId(99);
        mockUserFound(userService, 1, user);
        mockExpenseNotFound(expenseService, 99);
        assertThrows(ExpenseNotFoundException.class, () -> paymentService.createPayment(request, expense));
    }
}
