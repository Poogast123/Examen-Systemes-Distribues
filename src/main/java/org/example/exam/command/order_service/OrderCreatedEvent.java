package org.example.exam.command.order_service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.exam.OrderStatus;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {
    private String orderId;
    private Date orderDate;
    private String deliveryAddress;
    private OrderStatus status;
}
