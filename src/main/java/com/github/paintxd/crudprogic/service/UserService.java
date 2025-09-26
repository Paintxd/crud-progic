package com.github.paintxd.crudprogic.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.github.paintxd.crudprogic.dto.UserDto;
import com.github.paintxd.crudprogic.exception.DuplicatedEmailException;
import com.github.paintxd.crudprogic.exception.NotFoundException;
import com.github.paintxd.crudprogic.model.User;
import com.github.paintxd.crudprogic.repository.UserRepository;

import jakarta.validation.ConstraintViolationException;

@Service
public class UserService {
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Page<User> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("User id " + id + " not found"));
    }

    public User createUser(UserDto userDto) {
        try {
            var user = new User(userDto.getName(), userDto.getEmail());
            return userRepository.save(user);
        } catch (ConstraintViolationException | DataIntegrityViolationException e) {
            throw new DuplicatedEmailException();
        }
    }

    public User updateUser(Long id, UserDto userDto) {
        var user = getUserById(id);
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        try {
            return userRepository.save(user);
        } catch (ConstraintViolationException e) {
            throw new DuplicatedEmailException();
        }
    }
    
    public void deleteUser(Long id) {
        var user = getUserById(id);
        userRepository.delete(user);
    }
}
