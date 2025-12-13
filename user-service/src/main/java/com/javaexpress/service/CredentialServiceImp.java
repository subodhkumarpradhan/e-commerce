package com.javaexpress.service;

import com.javaexpress.dto.CredentialDto;
import com.javaexpress.exception.ResourceFoundException;
import com.javaexpress.mapper.CredentialMapper;
import com.javaexpress.repository.CredentialRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CredentialServiceImp implements CredentialService {

    @Autowired
    private CredentialRepository credentialRepository;
    @Autowired
    private CredentialMapper credentialMapper;

    @Override
    public CredentialDto findByUsername(String username) {
        return credentialRepository.findByusername(username).map(credentialMapper::toDto)
                .orElseThrow(() -> new ResourceFoundException("Username not found in DB"));
    }
}
