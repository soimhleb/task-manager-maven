package task.model;

import task.annotation.Validate;
import task.annotation.OrderType;
import java.time.LocalDateTime;

public class Order {
    @Validate
    private Long id;
    private String description;
    @OrderType
    private OrderTypeEnum orderType;
    private LocalDateTime createdAt;
    private OrderStatus status;

    public Order(Long id, String description, OrderTypeEnum orderType) {
        this.id = id; this.description = description; this.orderType = orderType;
        this.createdAt = LocalDateTime.now(); this.status = OrderStatus.CREATED;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public OrderTypeEnum getOrderType() {
        return orderType;
    }
    public void setOrderType(OrderTypeEnum orderType) {
        this.orderType = orderType;
    }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    @Override public String toString() { return "main.task.model.Order{id="+id+", type="+orderType+", status="+status+"}"; }
}