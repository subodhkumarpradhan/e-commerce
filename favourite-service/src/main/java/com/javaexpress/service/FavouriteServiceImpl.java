package com.javaexpress.service;

import com.javaexpress.dto.FavouriteRequestDto;
import com.javaexpress.dto.FavouriteResponseDto;
import com.javaexpress.dto.ProductResponseDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.ResourceNotFoundException;
import com.javaexpress.feignclients.ProductFeignClient;
import com.javaexpress.feignclients.UserFeignClient;
import com.javaexpress.models.Favourite;
import com.javaexpress.repository.FavouriteRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FavouriteServiceImpl implements FavouriteService{

    @Autowired
    private FavouriteRepository favouriteRepository;
    @Autowired
    private ProductFeignClient productFeignClient;
    @Autowired
    private UserFeignClient userFeignClient;

    @Override
    public FavouriteResponseDto save(FavouriteRequestDto request) {
        UserDto userDto = validateUser(request.getUserId());
        if (userDto==null){
            throw new ResourceNotFoundException("User Id not found in DB");
        }
        ProductResponseDto responseDto = validateProduct(request.getProductId());
        if (responseDto==null){
            throw new ResourceNotFoundException("Product not found in DB");
        }
        Favourite favourite = new Favourite();
        BeanUtils.copyProperties(request, favourite);
        Favourite dbFavourite = favouriteRepository.save(favourite);
        return mapToFavouriteResponse(dbFavourite);
    }

    @Override
    public void delete(Long favouriteId) {
        Favourite favourite = favouriteRepository.findById(favouriteId).orElseThrow(
                ()->new ResourceNotFoundException("Favourite not found in DB"));
        favouriteRepository.deleteById(favouriteId);
    }

    @Override
    public FavouriteResponseDto findById(Long favouriteId) {
        Favourite dbFavourite = favouriteRepository.findById(favouriteId).orElseThrow(
                ()->new ResourceNotFoundException("Favourite not found in DB"));
        FavouriteResponseDto response = new FavouriteResponseDto();
        BeanUtils.copyProperties(dbFavourite, response);
        return response;
    }

    private ProductResponseDto validateProduct(Integer productId) {
        return productFeignClient.getProduct(productId.longValue());
    }

    private UserDto validateUser(Long userId) {
       return userFeignClient.fetchUser(userId.intValue());
    }

    private FavouriteResponseDto mapToFavouriteResponse(Favourite dbFavourite) {
        FavouriteResponseDto response = new FavouriteResponseDto();
        BeanUtils.copyProperties(dbFavourite, response);
        return response;
    }


}
