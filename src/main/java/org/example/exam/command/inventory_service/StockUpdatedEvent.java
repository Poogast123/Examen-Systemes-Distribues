package org.example.exam.command.inventory_service;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class StockUpdatedEvent {
    private String id;
    private int quantity;
    private int newStockLevel;
}