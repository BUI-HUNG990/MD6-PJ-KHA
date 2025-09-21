package edu.service;

import edu.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO getById(Long id);

    List<UserDTO> listAll();
}
