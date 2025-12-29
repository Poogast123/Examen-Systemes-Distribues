package org.example.exam.command.order_service;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderLineAddedEvent {
    private String orderId;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
}
