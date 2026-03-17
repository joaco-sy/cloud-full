package ar.com.jconte.repartija.service;

import ar.com.jconte.repartija.dto.user.UserRequest;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.repository.UserRepository;
import ar.com.jconte.repartija.service.errors.EmailAlreadyExistsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void test00_createUser_throwsException_whenEmailExists() {
        UserRequest request = new UserRequest("Juan", "juan@email.com");
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);
        assertThrows(EmailAlreadyExistsException.class, () -> userService.createUser(request));
        verify(userRepository, never()).save(any(User.class));
    }
}
