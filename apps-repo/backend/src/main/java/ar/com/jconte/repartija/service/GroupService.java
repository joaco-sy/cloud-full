package ar.com.jconte.repartija.service;

import ar.com.jconte.repartija.dto.balance.BalanceResponse;
import ar.com.jconte.repartija.dto.expense.ExpenseRequest;
import ar.com.jconte.repartija.dto.expense.ExpenseResponse;
import ar.com.jconte.repartija.dto.group.GroupRequest;
import ar.com.jconte.repartija.dto.group.GroupResponse;
import ar.com.jconte.repartija.dto.transfer.TransferRequest;
import ar.com.jconte.repartija.dto.user.UserResponse;
import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.Expense;
import ar.com.jconte.repartija.model.manager.group.Group;
import ar.com.jconte.repartija.dto.transfer.TransferResponse;
import ar.com.jconte.repartija.model.manager.Transfer.Transfer;
import ar.com.jconte.repartija.repository.GroupRepository;
import ar.com.jconte.repartija.service.errors.GroupNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GroupService {
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private ExpenseService expenseService;
    @Autowired
    private UserService userService;
    @Autowired
    private BalanceService balanceService;
    @Autowired
    private TransferService transferService;


    public List<GroupResponse> getAllGroups() {
        return groupRepository.findAll().stream().map(this::toDto).toList();
    }

    public GroupResponse createGroup(GroupRequest request) {
        Group group = new Group();
        group.setName(request.getName());
        List<User> users = new ArrayList<>();
        for (Integer id : request.getUserIds()) {
            users.add(userService.findById(id));
        }
        group.setUsers(users);
        group = groupRepository.save(group);
        return toDto(group);
    }

    public Group findById(Integer id) {
        return groupRepository.findById(id).orElseThrow(GroupNotFoundException::new);
    }

    public ExpenseResponse createExpense(ExpenseRequest expenseRequest, Integer groupId) {
        Group group = findById(groupId);
        return expenseService.createExpense(expenseRequest, group);
    }

    public List<ExpenseResponse> getExpensesByGroup(Integer groupId) {
        return expenseService.findByGroupId(groupId).stream().map(expenseService::toDto).toList();
    }

    public List<UserResponse> getUsersByGroup(Integer groupId) {
        return userService.findByGroupId(groupId).stream().map(userService::toDto).toList();
    }

    public void deleteExpense(Integer groupId, Integer expenseId) {
        findById(groupId);
        expenseService.deleteExpense(expenseId);
    }

    public GroupResponse toDto(Group group) {
        return new GroupResponse(group.getId(), group.getName(), group.getUsers().stream().map(User::getId).collect(Collectors.toList()), group.getExpenses().stream().map(Expense::getId).collect(Collectors.toList()), group.getCreatedAt(), group.getUpdatedAt());
    }

    public void deleteGroup(Integer groupId) {
        groupRepository.deleteById(groupId);
    }

    public void addUserToGroup(Integer groupId, Integer userId) {
        Group group = findById(groupId);
        User user = userService.findById(userId);
        group.getUsers().add(user);
        groupRepository.save(group);
    }

    public void removeUserFromGroup(Integer groupId, Integer userId) {
        Group group = findById(groupId);
        group.removeUser(userId);
        groupRepository.save(group);
    }

    public List<BalanceResponse> getBalancesByGroup(Integer groupId) {
        Group group = findById(groupId);
        group.getUserBalances();
        return group.getUserBalances().stream()
                .map(balanceService::toDto).collect(Collectors.toList());
    }

    public List<TransferResponse> getTransfersByGroup(Integer groupId) {
        Group group = findById(groupId);
        List<Transfer> transfers = group.calculateTransfers();
        transfers.addAll(group.getCompletedTransfers());
        return transfers.stream().map(transferService::toDto).toList();
    }

    public TransferResponse saveTransfer(Integer groupId, TransferRequest transferRequest) {
        Group group = findById(groupId);
        User sender = userService.findById(transferRequest.getSenderId());
        User receiver = userService.findById(transferRequest.getReceiverId());
        Transfer transfer = transferService.createTransfer(group, sender, receiver, transferRequest.getAmount());
        transfer.setCompleted(true);
        return transferService.toDto(transfer);
    }

    public void deleteTransfer(Integer groupId, Integer transferId) {
        Group group = findById(groupId);
        group.removeTransfer(transferId);
        groupRepository.save(group);
    }
}
