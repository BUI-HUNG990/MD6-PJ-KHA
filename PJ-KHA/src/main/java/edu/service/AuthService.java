package edu.service;

import edu.dto.AuthRequest;
import edu.dto.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest request);
}

