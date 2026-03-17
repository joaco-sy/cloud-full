package ar.com.jconte.repartija.controller;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import ar.com.jconte.repartija.model.manager.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

class UserControllerTest extends BaseControllerTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void test00_getAllUsers_returnsList() throws Exception {
        User juan = new User();
        juan.setId(1);
        juan.setName("Juan");
        juan.setEmail("juan@mail.com");
        User ana = new User();
        ana.setId(2);
        ana.setName("Ana");
        ana.setEmail("ana@mail.com");
        when(userRepository.findAll()).thenReturn(List.of(juan, ana));
        mockMvc.perform(get("/api/users")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$", hasSize(2))).andExpect(jsonPath("$[0].id").value(1)).andExpect(jsonPath("$[0].name").value("Juan")).andExpect(jsonPath("$[0].email").value("juan@mail.com")).andExpect(jsonPath("$[1].name").value("Ana")).andExpect(jsonPath("$[1].email").value("ana@mail.com"));
    }

    @Test
    void test01_createUser_returnsCreatedUser() throws Exception {
        User saved = new User();
        saved.setId(1);
        saved.setName("Pedro");
        saved.setEmail("pedro@mail.com");
        when(userRepository.save(any(User.class))).thenReturn(saved);
        User requestUser = new User();
        requestUser.setName("Pedro");
        requestUser.setEmail("pedro@mail.com");
        mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestUser))).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$.id").value(1)).andExpect(jsonPath("$.name").value("Pedro")).andExpect(jsonPath("$.email").value("pedro@mail.com"));
    }

    @Test
    void test02_createUser_nameMissing_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content("{\"email\":\"test@mail.com\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("NotEmpty"));
    }

    @Test
    void test03_createUser_emailMissing_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Test\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.email.code").value("NotBlank"));
    }

    @Test
    void test04_createUser_nameTooShort_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Te\",\"email\":\"test@mail.com\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("Size"));
    }

    @Test
    void test05_createUser_nameTooLong_returnsValidationError() throws Exception {
        String longName = "T".repeat(51);
        mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"" + longName + "\",\"email\":\"test@mail.com\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("Size"));
    }

    @Test
    void test06_createUser_emailInvalid_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"ValidName\",\"email\":\"invalid-email\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.email.code").value("Email"));
    }
}
