package org.example.exam.command.inventory_service;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import lombok.NoArgsConstructor;
import org.example.exam.ProductStatus;

@Aggregate
@NoArgsConstructor
public class ProductAggregate {

    @AggregateIdentifier
    private String productId;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;


    @CommandHandler
    public ProductAggregate(CreateProductCommand cmd) {
        if (cmd.getPrice() < 0) throw new IllegalArgumentException("Prix négatif interdit");

        AggregateLifecycle.apply(new ProductCreatedEvent(
                cmd.getId(),
                cmd.getName(),
                cmd.getPrice(),
                cmd.getQuantity(),
                cmd.getCategoryId(),
                ProductStatus.DISPONIBLE // Statut par défaut
        ));
    }

    @CommandHandler
    public void handle(UpdateStockCommand cmd) {
        if (this.quantity + cmd.getQuantity() < 0) {
            throw new IllegalStateException("Stock insuffisant");
        }
        AggregateLifecycle.apply(new StockUpdatedEvent(
                cmd.getId(),
                cmd.getQuantity(),
                this.quantity + cmd.getQuantity()
        ));
    }

    @CommandHandler
    public void handle(ChangeProductStatusCommand cmd) {
        AggregateLifecycle.apply(new ProductStatusChangedEvent(
                cmd.getId(),
                cmd.getNewStatus()
        ));
    }


    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.productId = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(StockUpdatedEvent event) {
        this.quantity = event.getNewStockLevel();
    }

    @EventSourcingHandler
    public void on(ProductStatusChangedEvent event) {
        this.status = event.getNewStatus();
    }
}