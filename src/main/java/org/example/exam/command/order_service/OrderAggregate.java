package org.example.exam.command.order_service;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import lombok.NoArgsConstructor;
import org.example.exam.OrderStatus;

import java.util.Date;

@Aggregate
@NoArgsConstructor
public class OrderAggregate {

    @AggregateIdentifier
    private String orderId;
    private Date orderDate;
    private Date deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;

    @CommandHandler
    public OrderAggregate(CreateOrderCommand cmd) {
        AggregateLifecycle.apply(new OrderCreatedEvent(
                cmd.getOrderId(),
                cmd.getOrderDate(),
                cmd.getDeliveryAddress(),
                OrderStatus.CREATED
        ));
    }

    @CommandHandler
    public void handle(AddOrderLineCommand cmd) {
        if (this.status != OrderStatus.CREATED) {
            throw new IllegalStateException("Impossible d'ajouter des items à une commande déjà validée");
        }
        AggregateLifecycle.apply(new OrderLineAddedEvent(
                cmd.getOrderId(),
                cmd.getProductId(),
                cmd.getQuantity(),
                cmd.getUnitPrice(),
                cmd.getDiscount()
        ));
    }

    @CommandHandler
    public void handle(CancelOrderCommand cmd) {
        AggregateLifecycle.apply(new OrderCanceledEvent(
                cmd.getOrderId(),
                OrderStatus.CANCELLED
        ));
    }


    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getOrderId();
        this.orderDate = event.getOrderDate();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(OrderLineAddedEvent event) {
    }

    @EventSourcingHandler
    public void on(OrderCanceledEvent event) {
        this.status = event.getStatus();
    }
}