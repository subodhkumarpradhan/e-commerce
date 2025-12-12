package com.javaexpress.dto;

import com.javaexpress.models.Credential;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Integer userId;
    private String firstName;
    private String lastName;
    private String emailAddress;
    private String contact;

    private CredentialDto credential;
}
