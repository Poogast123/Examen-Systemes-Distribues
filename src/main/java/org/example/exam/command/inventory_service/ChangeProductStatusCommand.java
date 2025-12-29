package org.example.exam.command.inventory_service;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.exam.ProductStatus;

@Data @NoArgsConstructor @AllArgsConstructor
public class ChangeProductStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private ProductStatus newStatus;
}
