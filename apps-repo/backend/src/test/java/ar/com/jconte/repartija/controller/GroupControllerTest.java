package ar.com.jconte.repartija.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import ar.com.jconte.repartija.dto.group.GroupRequest;
import ar.com.jconte.repartija.dto.group.GroupResponse;
import ar.com.jconte.repartija.service.GroupService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

class GroupControllerTest extends BaseControllerTest {

    @MockBean
    protected GroupService groupService;

    @Test
    void test00GetAllGroups_returnsList() throws Exception {
        GroupResponse resp1 = new GroupResponse(1, "Group 1", null, null, null, null);
        GroupResponse resp2 = new GroupResponse(2, "Group 2", null, null, null, null);
        when(groupService.getAllGroups()).thenReturn(List.of(resp1, resp2));

        mockMvc.perform(get("/api/groups")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$", org.hamcrest.Matchers.hasSize(2))).andExpect(jsonPath("$[0].id").value(1)).andExpect(jsonPath("$[0].name").value("Group 1")).andExpect(jsonPath("$[1].id").value(2)).andExpect(jsonPath("$[1].name").value("Group 2"));
    }

    @Test
    void test01CreateGroup_returnsCreatedGroup() throws Exception {
        GroupResponse resp = new GroupResponse(10, "New Group", null, null, null, null);
        when(groupService.createGroup(any(GroupRequest.class))).thenReturn(resp);

        mockMvc.perform(post("/api/groups").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"New Group\"}")).andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON)).andExpect(jsonPath("$.id").value(10)).andExpect(jsonPath("$.name").value("New Group"));
    }

    @Test
    void test02CreateGroup_nameMissing_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/groups").contentType(MediaType.APPLICATION_JSON).content("{}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("NotEmpty"));
    }

    @Test
    void test03CreateGroup_nameTooShort_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/groups").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"A\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("Size"));
    }

    @Test
    void test04CreateGroup_nameTooLong_returnsValidationError() throws Exception {
        mockMvc.perform(post("/api/groups").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"" + "A".repeat(101) + "\"}")).andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.name.code").value("Size"));
    }
}
