package com.javaexpress.dto;

import com.javaexpress.models.RoleBasedAuthority;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CredentialDto {

    private String username;
    private String password;
    private RoleBasedAuthority roleBasedAuthority;
}
