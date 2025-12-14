package com.javaexpress.service;

import com.javaexpress.dto.FavouriteRequestDto;
import com.javaexpress.dto.FavouriteResponseDto;

public interface FavouriteService {
    FavouriteResponseDto save(FavouriteRequestDto request);
    void delete(Long favouriteId);
    FavouriteResponseDto findById(Long favouriteId);
}
