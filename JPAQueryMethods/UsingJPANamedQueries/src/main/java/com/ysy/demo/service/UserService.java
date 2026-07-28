package com.ysy.demo.service;

import com.ysy.demo.dto.UserDTO;
import com.ysy.demo.entity.User;
import com.ysy.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    public List<UserDTO> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public UserDTO findById(Long id) {
        return userRepository.findById(id)
                .map(UserDTO::fromEntity)
                .orElse(null);
    }

    public void save(UserDTO userDTO) {
        User user = userDTO.toEntity();
        userRepository.save(user);
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    public List<UserDTO> findByLastname(String lastname) {
        return userRepository.findByLastname(lastname)
                .stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
