package ar.com.jconte.repartija.dto.expense;

import java.time.LocalDateTime;
import java.util.List;

public class ExpenseResponse {
    private Integer id;
    private String name;
    private Double amount;
    private List<Integer> debtorIds;
    private Integer groupId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ExpenseResponse(Integer id, String name, Double amount, List<Integer> debtorIds, Integer groupId, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.debtorIds = debtorIds;
        this.groupId = groupId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getAmount() {
        return amount;
    }

    public List<Integer> getDebtorIds() {
        return debtorIds;
    }

    public Integer getGroupId() {
        return groupId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
