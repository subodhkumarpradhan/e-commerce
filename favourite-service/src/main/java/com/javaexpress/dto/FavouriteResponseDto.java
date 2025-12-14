package com.javaexpress.dto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FavouriteResponseDto {

    private Long id;
    private Long userId;
    private Integer productId;
}
