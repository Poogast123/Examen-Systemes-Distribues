package org.example.exam.command.inventory_service;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class CreateProductCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private double price;
    private int quantity;
    private String categoryId;
}

