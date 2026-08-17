package com.example.session10.model.dto.reponse;

import jakarta.persistence.Table;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserLoginResponse {
    private String username;
    private String type;
    private String access_token;
}
