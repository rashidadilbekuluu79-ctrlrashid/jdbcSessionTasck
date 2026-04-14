package org.example.model;

import lombok.*;
import org.example.emums.Status;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private String orderName;
    private int amount;
    private Status status;

    public Order(String orderName, int amount, Status status) {
        this.orderName = orderName;
        this.amount = amount;
        this.status = status;
    }
}
