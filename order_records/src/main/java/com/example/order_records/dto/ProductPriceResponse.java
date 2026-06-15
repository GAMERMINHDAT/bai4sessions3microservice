package com.example.order_records.dto;

import lombok.Data;

@Data
public class ProductPriceResponse {
    private Long id;
    private String name;
    private Double price;
}