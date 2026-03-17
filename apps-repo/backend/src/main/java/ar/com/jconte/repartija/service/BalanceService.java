package ar.com.jconte.repartija.service;

import ar.com.jconte.repartija.dto.balance.BalanceResponse;
import ar.com.jconte.repartija.dto.user.UserRequest;
import ar.com.jconte.repartija.dto.user.UserResponse;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.balance.Balance;
import ar.com.jconte.repartija.repository.UserRepository;
import ar.com.jconte.repartija.service.errors.EmailAlreadyExistsException;
import ar.com.jconte.repartija.service.errors.UserNotFoundException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BalanceService {

    public BalanceResponse toDto(Balance balance) {
        return new BalanceResponse(
            balance.getUserId(), balance.getAmount()
        );
    }
}
