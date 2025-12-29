package org.example.exam.command.inventory_service;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.exam.ProductStatus;

@Data @NoArgsConstructor @AllArgsConstructor
public class ProductCreatedEvent {
    private String id;
    private String name;
    private double price;
    private int quantity;
    private String categoryId;
    private ProductStatus status;
}


