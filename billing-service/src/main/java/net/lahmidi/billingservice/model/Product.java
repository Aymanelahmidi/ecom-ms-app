package net.lahmidi.billingservice.model;

import com.fasterxml.jackson.core.JsonToken;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private double price;
    private int quantity;
}
