package ar.com.jconte.repartija.repository;

import ar.com.jconte.repartija.model.manager.group.payment.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {
    List<Payment> findByExpenseId(Integer expenseId);
}
