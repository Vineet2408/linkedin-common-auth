package com.shuttle.linkedIn.commonAuth.auth;

import lombok.Builder;
import lombok.Getter;

import java.util.Set;

@Getter
@Builder
public class AuthContext {

    private Long userId;
    private Long email;
    private Long username;
    private Set<String> roles;
}
