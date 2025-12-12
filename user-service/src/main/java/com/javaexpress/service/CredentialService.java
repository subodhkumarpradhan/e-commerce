package com.javaexpress.service;

import com.javaexpress.dto.CredentialDto;

public interface CredentialService {
    CredentialDto findByUsername(String username);
}
