package com.javaexpress.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductUpdateDto {

    private Long id;
    private Integer stock;
}
