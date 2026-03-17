package ar.com.jconte.repartija.service;

import ar.com.jconte.repartija.dto.user.UserRequest;
import ar.com.jconte.repartija.dto.user.UserResponse;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.repository.UserRepository;
import ar.com.jconte.repartija.service.errors.EmailAlreadyExistsException;
import ar.com.jconte.repartija.service.errors.UserNotFoundException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public UserResponse createUser(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new EmailAlreadyExistsException();
        }
        User user = fromDto(userRequest);
        return toDto(userRepository.save(user));
    }

    public User findById(Integer id) {
        return userRepository.findById(id).orElseThrow(UserNotFoundException::new);
    }


    public List<User> findByGroupId(Integer groupId) {
        return userRepository.findByGroupsId(groupId);
    }

    private User fromDto(UserRequest userRequest) {
        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        return user;
    }

    public UserResponse toDto(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}
