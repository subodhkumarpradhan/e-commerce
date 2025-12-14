package com.javaexpress.feignclients;

import com.javaexpress.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USER-SERVICE", path = "/api/users")
public interface UserFeignClient {

    @GetMapping("/{userId}")
    public UserDto fetchUser(@PathVariable Integer userId);
}
