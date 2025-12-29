package org.example.exam.command.inventory_service;


import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.exam.ProductStatus;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProductStatusChangedEvent {
    private String id;
    private ProductStatus newStatus;
}