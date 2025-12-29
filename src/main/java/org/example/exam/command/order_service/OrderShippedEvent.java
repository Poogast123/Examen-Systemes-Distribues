package org.example.exam.command.order_service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.exam.OrderStatus;

// Événements sans commande explicite dans le diagramme, mais nécessaires
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderShippedEvent {
    private String orderId;
    private OrderStatus status;
}
