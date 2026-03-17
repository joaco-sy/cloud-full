package ar.com.jconte.repartija.service;

import ar.com.jconte.repartija.dto.payment.PaymentRequest;
import ar.com.jconte.repartija.dto.payment.PaymentResponse;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.Expense;
import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import ar.com.jconte.repartija.repository.PaymentRepository;
import ar.com.jconte.repartija.service.errors.PaymentNotFoundException;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private UserService userService;

    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll().stream().map(this::toDto).toList();
    }

    public Payment findById(Integer id) {
        return paymentRepository.findById(id).orElseThrow(PaymentNotFoundException::new);
    }

    public PaymentResponse createPayment(PaymentRequest paymentRequest, Expense expense) {
        User user = userService.findById(paymentRequest.getCreditorId());
        Payment payment = fromDto(paymentRequest, user, expense);
        payment = paymentRepository.save(payment);
        return toDto(payment);
    }

    private Payment fromDto(PaymentRequest dto, User user, Expense expense) {
        Payment payment = new Payment();
        payment.setAmount(dto.getAmount());
        payment.setCreditor(user);
        payment.setExpense(expense);
        return payment;
    }

    public PaymentResponse toDto(Payment payment) {
        return new PaymentResponse(payment.getId(), payment.getAmount(), payment.getCreditor().getId(), payment.getExpense().getId(), payment.getCreatedAt(), payment.getUpdatedAt());
    }

    public List<Payment> findByExpenseId(Integer expenseId) {
        return paymentRepository.findByExpenseId(expenseId);
    }

    public void deletePayment(Integer paymentId) {
        paymentRepository.deleteById(paymentId);
    }
    public PaymentResponse updatePayment(PaymentRequest paymentRequest, Expense expense, Integer paymentId) {
        Payment payment = findById(paymentId);
        User user = userService.findById(paymentRequest.getCreditorId());
        payment.setAmount(paymentRequest.getAmount());
        payment.setCreditor(user);
        payment.setExpense(expense);
        payment = paymentRepository.save(payment);
        return toDto(payment);
    }
}
