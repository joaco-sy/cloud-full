package ar.com.jconte.repartija.controller;
import io.swagger.v3.oas.annotations.Operation;
import ar.com.jconte.repartija.utils.Messages;

import ar.com.jconte.repartija.dto.payment.PaymentResponse;
import ar.com.jconte.repartija.service.PaymentService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController extends BaseController {

    @Autowired
    private PaymentService paymentService;

    @Operation(summary = Messages.PAYMENT_GET_ALL_SUMMARY, description = Messages.PAYMENT_GET_ALL)
    @GetMapping
    public List<PaymentResponse> getAllPayments() {
        return paymentService.getAllPayments();
    }
}
