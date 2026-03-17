package ar.com.jconte.repartija.controller;

import ar.com.jconte.repartija.dto.expense.ExpenseRequest;
import ar.com.jconte.repartija.dto.expense.ExpenseResponse;
import ar.com.jconte.repartija.dto.group.GroupRequest;
import ar.com.jconte.repartija.dto.group.GroupResponse;
import ar.com.jconte.repartija.dto.transfer.TransferRequest;
import ar.com.jconte.repartija.dto.transfer.TransferResponse;
import ar.com.jconte.repartija.dto.user.UserResponse;
import ar.com.jconte.repartija.model.manager.group.Group;
import ar.com.jconte.repartija.service.GroupService;
import java.util.List;

import ar.com.jconte.repartija.utils.Messages;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/groups")
public class GroupController extends BaseController {

    @Autowired
    private GroupService groupService;

    @GetMapping
    @Operation(summary = Messages.GROUP_GET_ALL_SUMMARY, description = Messages.GROUP_GET_ALL)
    public List<GroupResponse> getAllGroups() {
        return groupService.getAllGroups();
    }

    @GetMapping("/{groupId}")
    @Operation(summary = Messages.GROUP_GET_BY_ID_SUMMARY, description = Messages.GROUP_GET_BY_ID)
    public ResponseEntity<GroupResponse> getGroupById(@PathVariable Integer groupId) {
        Group group = groupService.findById(groupId);
        return ResponseEntity.ok(groupService.toDto(group));
    }

    @PostMapping
    @Operation(summary = Messages.GROUP_CREATE_SUMMARY, description = Messages.GROUP_CREATE)
    public ResponseEntity<?> createGroup(@Valid @RequestBody GroupRequest groupRequest) {
        return createEntity(groupRequest, groupService::createGroup);
    }

    @GetMapping("/{groupId}/expenses")
    @Operation(summary = Messages.GROUP_GET_EXPENSES_SUMMARY, description = Messages.GROUP_GET_EXPENSES)
    public List<ExpenseResponse> getExpensesByGroup(@PathVariable Integer groupId) {
        return groupService.getExpensesByGroup(groupId);
    }

    @PostMapping("/{groupId}/expenses")
    @Operation(summary = Messages.GROUP_CREATE_EXPENSE_SUMMARY, description = Messages.GROUP_CREATE_EXPENSE)
    public ResponseEntity<ExpenseResponse> createExpense(
            @PathVariable Integer groupId,
            @RequestBody @Valid ExpenseRequest expenseRequest) {
        ExpenseResponse response = groupService.createExpense(expenseRequest, groupId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{groupId}/users")
    @Operation(summary = Messages.GROUP_GET_USERS_SUMMARY, description = Messages.GROUP_GET_USERS)
    public List<UserResponse> getUsersByGroup(@PathVariable Integer groupId) {
        return groupService.getUsersByGroup(groupId);
    }

    @DeleteMapping("/{groupId}/expenses/{expenseId}")
    @Operation(summary = Messages.GROUP_DELETE_EXPENSE_SUMMARY, description = Messages.GROUP_DELETE_EXPENSE)
    public ResponseEntity<Void> deleteExpense(
            @PathVariable Integer groupId,
            @PathVariable Integer expenseId) {
        groupService.deleteExpense(groupId, expenseId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{groupId}")
    @Operation(summary = Messages.GROUP_DELETE_SUMMARY, description = Messages.GROUP_DELETE)
    public ResponseEntity<Void> deleteGroup(@PathVariable Integer groupId) {
        groupService.deleteGroup(groupId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{groupId}/users/{userId}")
    @Operation(summary = Messages.GROUP_ADD_USER_SUMMARY, description = Messages.GROUP_ADD_USER)
    public ResponseEntity<Void> addUserToGroup(@PathVariable Integer groupId, @PathVariable Integer userId) {
        groupService.addUserToGroup(groupId, userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{groupId}/users/{userId}")
    @Operation(summary = Messages.GROUP_REMOVE_USER_SUMMARY, description = Messages.GROUP_REMOVE_USER)
    public ResponseEntity<Void> removeUserFromGroup(
            @PathVariable Integer groupId,
            @PathVariable Integer userId) {
        groupService.removeUserFromGroup(groupId, userId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Obtener balances de gasto", description = "Devuelve el balance de cada usuario en el grupo indicado.")
    @GetMapping("/{groupId}/balances")
    public ResponseEntity<?> getBalancesByGroup(@PathVariable Integer groupId) {
        return ResponseEntity.ok(groupService.getBalancesByGroup(groupId));
    }

    @GetMapping("/{groupId}/transfers")
    @Operation(summary = "Obtener transferencias sugeridas", description = "Devuelve las transferencias sugeridas para saldar las deudas del grupo.")
    public ResponseEntity<List<TransferResponse>> getTransfersByGroup(@PathVariable Integer groupId) {
        return ResponseEntity.ok(groupService.getTransfersByGroup(groupId));
    }

    @PostMapping("/{groupId}/transfers")
    @Operation(summary = "Guardar transferencia", description = "Guarda una transferencia real entre usuarios del grupo.")
    public ResponseEntity<TransferResponse> saveTransfer(
            @PathVariable Integer groupId,
            @RequestBody TransferRequest transferRequest) {
        return ResponseEntity.ok(groupService.saveTransfer(groupId, transferRequest));
    }

    @DeleteMapping("/{groupId}/transfers/{transferId}")
    @Operation(summary = "Borrar transferencia", description = "Elimina una transferencia real entre usuarios del grupo.")
    public ResponseEntity<Void> deleteTransfer(
            @PathVariable Integer groupId,
            @PathVariable Integer transferId) {
        groupService.deleteTransfer(groupId, transferId);
        return ResponseEntity.ok().build();
    }
}
