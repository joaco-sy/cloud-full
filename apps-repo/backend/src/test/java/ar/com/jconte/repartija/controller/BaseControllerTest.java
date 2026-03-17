package ar.com.jconte.repartija.controller;

import ar.com.jconte.repartija.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest({PingController.class, UserController.class, PaymentController.class, ExpenseController.class, GroupController.class})
abstract class BaseControllerTest {

    @Autowired
    protected MockMvc mockMvc;

    @MockBean
    protected UserRepository userRepository;

    @MockBean
    protected PaymentRepository paymentRepository;

    @MockBean
    protected ExpenseRepository expenseRepository;

    @MockBean
    protected GroupRepository groupRepository;
}
