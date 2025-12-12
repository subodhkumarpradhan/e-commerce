package com.javaexpress.service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.mapper.UserMapper;
import com.javaexpress.models.Credential;
import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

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
        Optional<User> userOptional = userRepository.findById(userId);
        return userOptional.map(user -> userMapper.toDto(user)).orElse(null);
    }

    @Override
    public UserDto update(Integer userId, UserDto userDto) {
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isPresent()){
            User user = userOptional.get();
            user.setEmail(userDto.getEmailAddress());
            user.setPhone(userDto.getContact());
            User dbUser = userRepository.save(user);
            return userMapper.toDto(dbUser);
        }
        return null;
    }
}
