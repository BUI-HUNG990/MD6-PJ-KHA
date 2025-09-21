package edu.dto;

import java.util.Set;

public record AuthResponse(String token, String tokenType, Set<String> roles) {
}
