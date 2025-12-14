package com.javaexpress.dto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FavouriteRequestDto {

    private Long userId;
    private Integer productId;
}
