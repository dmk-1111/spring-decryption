package com.kh.practice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderItem {

    private Integer qty;
    private BigDecimal price;
}
