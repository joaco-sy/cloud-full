package ar.com.jconte.repartija.service;

import static org.mockito.Mockito.when;

import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.Expense;
import ar.com.jconte.repartija.service.errors.ExpenseNotFoundException;
import ar.com.jconte.repartija.service.errors.UserNotFoundException;

public class ServiceMocks {
  public static void mockUserFound(UserService userService, int id, User user) {
    when(userService.findById(id)).thenReturn(user);
  }

  public static void mockUserNotFound(UserService userService, int id) {
    when(userService.findById(id)).thenThrow(new UserNotFoundException());
  }

  public static void mockExpenseFound(ExpenseService expenseService, int id, Expense expense) {
    when(expenseService.findById(id)).thenReturn(expense);
  }

  public static void mockExpenseNotFound(ExpenseService expenseService, int id) {
    when(expenseService.findById(id)).thenThrow(new ExpenseNotFoundException());
  }
}
