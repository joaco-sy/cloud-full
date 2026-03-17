package ar.com.jconte.repartija.service;

import ar.com.jconte.repartija.dto.expense.ExpenseRequest;
import ar.com.jconte.repartija.dto.expense.ExpenseResponse;
import ar.com.jconte.repartija.dto.payment.PaymentRequest;
import ar.com.jconte.repartija.dto.payment.PaymentResponse;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.Expense;
import ar.com.jconte.repartija.model.manager.group.Group;
import ar.com.jconte.repartija.repository.ExpenseRepository;
import ar.com.jconte.repartija.service.errors.ExpenseNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private PaymentService paymentsService;

    @Autowired
    private UserService userService;


    public List<ExpenseResponse> getAllExpenses() {
        return expenseRepository.findAll().stream().map(this::toDto).toList();
    }

    public ExpenseResponse createExpense(ExpenseRequest expenseRequest, Group group) {
        List<User> debtors = new ArrayList<>(group.getUsers());
        Expense expense = fromDto(expenseRequest, group, debtors);
        expense = expenseRepository.save(expense);
        return toDto(expense);
    }

    public List<PaymentResponse> getPaymentsByExpense(Integer expenseId) {
        return paymentsService.findByExpenseId(expenseId).stream().map(paymentsService::toDto).toList();
    }

    public Expense findById(Integer id) {
        return expenseRepository.findById(id).orElseThrow(ExpenseNotFoundException::new);
    }

    public List<Expense> findByGroupId(Integer groupId) {
        return expenseRepository.findByGroupId(groupId);
    }

    private Expense fromDto(ExpenseRequest dto, Group group, List<User> debtors) {
        Expense expense = new Expense();
        expense.setName(dto.getName());
        expense.setDebtors(debtors);
        expense.setGroup(group);
        return expense;
    }

    public ExpenseResponse toDto(Expense expense) {
        return new ExpenseResponse(expense.getId(), expense.getName(), expense.getAmount(), expense.getDebtors().stream().map(User::getId).collect(Collectors.toList()), expense.getGroup().getId(), expense.getCreatedAt(), expense.getUpdatedAt());
    }

    public PaymentResponse createPayment(PaymentRequest paymentRequest, Integer expenseId) {
        Expense expense = findById(expenseId);
        return paymentsService.createPayment(paymentRequest, expense);
    }

    public void deleteExpense(Integer expenseId) {
        expenseRepository.deleteById(expenseId);
    }

    public void deletePayment(Integer expenseId, Integer paymentId) {
        findById(expenseId);
        paymentsService.deletePayment(paymentId);
    }

    public PaymentResponse updatePayment(PaymentRequest paymentRequest, Integer expenseId, Integer paymentId){
        Expense expense = findById(expenseId);
        return paymentsService.updatePayment(paymentRequest, expense, paymentId);
    }

    public Object getDebtorsOfExpense(Integer expenseId) {
        Expense expense = findById(expenseId);
        return expense.getDebtors().stream().map(userService::toDto).collect(Collectors.toList());
    }

    public void addDebtorToExpense(Integer expenseId, Integer userId) {
        Expense expense = findById(expenseId);
        User user = userService.findById(userId);
        expense.addDebtor(user);
        expenseRepository.save(expense);
    }

    public void removeDebtorFromExpense(Integer expenseId, Integer userId) {
        Expense expense = findById(expenseId);
        List<User> debtors = expense.getDebtors();
        debtors.removeIf(u -> u.getId().equals(userId));
        expense.setDebtors(debtors);
        expenseRepository.save(expense);
    }
}
