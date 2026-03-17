package ar.com.jconte.repartija.dto.group;

import java.time.LocalDateTime;
import java.util.List;

public class GroupResponse {
    private Integer id;
    private String name;
    private List<Integer> userIds;
    private List<Integer> expenseIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public GroupResponse(Integer id, String name, List<Integer> userIds, List<Integer> expenseIds, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.userIds = userIds;
        this.expenseIds = expenseIds;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getUserIds() {
        return userIds;
    }

    public List<Integer> getExpenseIds() {
        return expenseIds;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
