package ar.com.jconte.repartija.dto.group;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.List;

public class GroupRequest {
    @NotEmpty
    @Size(min = 3, max = 50)
    private String name;

    private List<Integer> userIds;
    private List<Integer> expenseIds;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<Integer> userIds) {
        this.userIds = userIds;
    }

    public List<Integer> getExpenseIds() {
        return expenseIds;
    }

    public void setExpenseIds(List<Integer> expenseIds) {
        this.expenseIds = expenseIds;
    }
}
