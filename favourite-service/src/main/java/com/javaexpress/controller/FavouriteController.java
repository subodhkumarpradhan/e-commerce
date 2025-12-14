package com.javaexpress.controller;

import com.javaexpress.dto.FavouriteRequestDto;
import com.javaexpress.dto.FavouriteResponseDto;
import com.javaexpress.service.FavouriteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/favourites")
@Slf4j
public class FavouriteController {

    @Autowired
    private FavouriteService favouriteService;

    @PostMapping
    public FavouriteResponseDto addFavourite(@RequestBody FavouriteRequestDto request){
        log.info("FavouriteController:: addFavourite {} ", request);
        return favouriteService.save(request);
    }

    @DeleteMapping("/{favouriteId}")
    public void updateFavourite(@PathVariable Long favouriteId){
        log.info("FavouriteController:: delete favourite by favouriteId {} ", favouriteId);
         favouriteService.delete(favouriteId);
    }

    @GetMapping("/{favouriteId}")
    public FavouriteResponseDto getFavourite(@PathVariable Long favouriteId){
        log.info("FavouriteController:: get favourite By id {} ", favouriteId);
        return favouriteService.findById(favouriteId);
    }
}
