package com.eventbuild.service;

import com.eventbuild.dto.PageResponse;
import com.eventbuild.dto.user.CreateUserRequest;
import com.eventbuild.dto.user.UpdateUserRequest;
import com.eventbuild.dto.user.UserResponse;
import com.eventbuild.entity.User;
import com.eventbuild.exception.ConflictException;
import com.eventbuild.exception.ResourceNotFoundException;
import com.eventbuild.mapper.UserMapper;
import com.eventbuild.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already exists");
        }
        User user = userMapper.toEntity(request);
        User saved = userRepository.save(user);
        return userMapper.toResponse(saved);
    }

    public PageResponse<UserResponse> getAllUsers(int page, int size) {
        Page<User> userPage = userRepository.findAll(PageRequest.of(page, size));
        List<UserResponse> responses = userPage.getContent().stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(responses, userPage.getNumber(), userPage.getSize(), 
                                  userPage.getTotalElements(), userPage.getTotalPages());
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return userMapper.toResponse(user);
    }

    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        return userMapper.toResponse(userRepository.save(user));
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepository.deleteById(id);
    }
}
