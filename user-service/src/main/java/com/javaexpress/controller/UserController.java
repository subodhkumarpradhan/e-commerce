package com.javaexpress.controller;

import com.javaexpress.dto.UserDto;
import com.javaexpress.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED) // 201
    public UserDto createUser(@RequestBody UserDto userDto) {
        log.info("UserController:: create User {}", userDto);
        return userService.save(userDto);
    }

    @GetMapping("/{userId}")
    public UserDto fetchUser(@PathVariable Integer userId) {
        log.info("UserController:: fetchUser for {}", userId);
        return userService.findById(userId);
    }

    @PutMapping("/{userId}")
    public UserDto createUser(@PathVariable Integer userId, @RequestBody UserDto userDto) {
        log.info("UserController:: update User Details based on userId {} {}", userDto, userId);
        return userService.update(userId, userDto);
    }

    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable Integer userId){
        log.info("UserController:: Delete user based on userId {}", userId);
        return userService.delete(userId);
    }
}
