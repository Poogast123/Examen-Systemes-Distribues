package org.example.exam.command.inventory_service;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class UpdateStockCommand {
    @TargetAggregateIdentifier
    private String id;
    private int quantity;
}