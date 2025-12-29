package org.example.exam.command.order_service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddOrderLineCommand {
    @TargetAggregateIdentifier
    private String orderId;
    private String productId;
    private int quantity;
    private double unitPrice;
    private double discount;
}