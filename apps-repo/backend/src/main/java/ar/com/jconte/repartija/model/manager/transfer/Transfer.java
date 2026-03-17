package ar.com.jconte.repartija.model.manager.Transfer;

import ar.com.jconte.repartija.model.manager.User;
import ar.com.jconte.repartija.model.manager.group.Group;
import ar.com.jconte.repartija.model.BaseEntity;
import jakarta.persistence.*;


@Entity
@Table(name = "TRANSFERS")
public class Transfer extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_id")
    private User sender;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_id")
    private User receiver;

    @Column(nullable = false)
    private double amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private Group group;

    @Transient
    private Boolean completed;

    public Transfer() {
    }

    public Transfer(User sender, User receiver, double amount) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
    }

    public Transfer(User sender, User receiver, double amount, Group group) {
        this.sender = sender;
        this.receiver = receiver;
        this.amount = amount;
        this.group = group;
    }


    public Integer getId() {
        return id;
    }


    public User getSender() {
        return sender;
    }

    public void setSender(User sender) {
        this.sender = sender;
    }

    public User getReceiver() {
        return receiver;
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

}
