package com.models.dto;

import com.models.ROLE;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserDto {
    private String username;
    private String password;
    private ROLE role;
}
