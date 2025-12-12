package com.javaexpress.mapper;

import com.javaexpress.dto.CredentialDto;
import com.javaexpress.models.Credential;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CredentialMapper {

    CredentialDto toDto(Credential credential);
}
