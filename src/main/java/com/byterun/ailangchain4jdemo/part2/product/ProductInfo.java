package com.byterun.ailangchain4jdemo.part2.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
public class ProductInfo {
    private String name;
    private String evaluation;
    private double price;
    private boolean isStock;
    private String deliveryTime;
}
