package edu.service.impl;

import edu.dto.UserDTO;
import edu.mapper.MapperUtil;
import edu.repository.UserRepository;
import edu.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO getById(Long id) {
        return userRepository.findById(id).map(MapperUtil::toUserDTO).orElseThrow();
    }

    @Override
    public List<UserDTO> listAll() {
        return userRepository.findAll().stream().map(MapperUtil::toUserDTO).collect(Collectors.toList());
    }
}

