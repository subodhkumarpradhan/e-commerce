package com.javaexpress.service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.ResourceFoundException;
import com.javaexpress.mapper.UserMapper;
import com.javaexpress.models.Credential;
import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDto save(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        Credential credential = user.getCredential();
        // BiDirectional
        credential.setUser(user);
        User dbUser = userRepository.save(user);
        return userMapper.toDto(dbUser);
    }

    @Override
    public UserDto findById(Integer userId) {
        return userRepository.findById(userId).map(userMapper::toDto)
                .orElseThrow(() -> new ResourceFoundException("User not found in DB"));
    }

    @Override
    public UserDto update(Integer userId, UserDto userDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceFoundException("User not found in DB"));
        user.setEmail(userDto.getEmailAddress());
        user.setPhone(userDto.getContact());
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public String delete(Integer userId) {
        return userRepository.findById(userId)
                .map(user -> {
                    userRepository.delete(user);
                    return "User deleted";
                }).orElse("User not found on DB");
    }
}
