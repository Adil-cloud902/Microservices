package net.youssfi.billingservice.model;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    private long id;
    private String name;
    private int quantity;
    private double price;
}
