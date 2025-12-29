package org.example.analyticsservice.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class OrderEvent {
    private String id;
    private Double totalAmount;
    private String status;
}