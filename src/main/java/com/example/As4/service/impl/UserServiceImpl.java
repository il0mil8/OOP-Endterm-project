package com.example.As4.service.impl;

import com.example.As4.model.dto.UserDTO;
import com.example.As4.model.entity.Camera;
import com.example.As4.repository.UserRepository;
import com.example.As4.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private UserDTO toDTO(Camera camera) {
        return UserDTO.builder()
                .itemName(camera.getItemName())
                .category(camera.getCategory())
                .pricePerDay(camera.getPricePerDay())
                .available(camera.isAvailable())
                .build();
    }

    @Override
    public UserDTO create(UserDTO dto) {
        Camera camera = Camera.builder()
                .itemName(dto.getItemName())
                .category(dto.getCategory())
                .pricePerDay(dto.getPricePerDay())
                .available(dto.isAvailable())
                .build();
        return toDTO(userRepository.save(camera));
    }

    @Override
    public UserDTO getById(Long id) {
        return toDTO(userRepository.findById(id).orElseThrow());
    }

    @Override
    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {
        Camera camera = userRepository.findById(id).orElseThrow();
        camera.setItemName(dto.getItemName());
        camera.setCategory(dto.getCategory());
        camera.setPricePerDay(dto.getPricePerDay());
        camera.setAvailable(dto.isAvailable());
        return toDTO(userRepository.save(camera));
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}