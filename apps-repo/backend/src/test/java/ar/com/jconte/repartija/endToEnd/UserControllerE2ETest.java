package ar.com.jconte.repartija.endToEnd;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class UserControllerE2ETest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void getAllUsers_returnsList() throws Exception {
        User juan = new User();
        User ana = new User();
        userRepository.save(juan);
        userRepository.save(ana);

        mockMvc.perform(get("/api/users")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$", hasSize(2))).andExpect(jsonPath("$[0].name", is("Juan"))).andExpect(jsonPath("$[0].email", is("juan@mail.com"))).andExpect(jsonPath("$[1].name", is("Ana"))).andExpect(jsonPath("$[1].email", is("ana@mail.com")));
    }

    @Test
    void createUser_persistsAndReturnsUser() throws Exception {
        User requestUser = new User();

        mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestUser))).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$.id", notNullValue())).andExpect(jsonPath("$.name", is("Pedro")));
    }
}
