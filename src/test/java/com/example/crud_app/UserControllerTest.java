package com.example.crud_app;


import com.example.crud_app.model.User;
import com.example.crud_app.repository.UserRepository;
import com.example.crud_app.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository repository;
    private UserService service;

    @BeforeEach
    void setUp() {
        repository = mock(UserRepository.class);
        service = new UserService(repository);
    }

    @Test
    void createUser_shouldAssignId() {
        User user = new User(null,"AKA47", "Ivan", "ivan@test.com");
        User savedUser = new User(1L, "AKA47", "Ivan", "ivan@test.com");

        when(repository.save(user)).thenReturn(savedUser);

        User result = service.create(user);

        assertNotNull(result.getId());
        assertEquals("Ivan", result.getName());
        verify(repository, times(1)).save(user);
    }

    @Test
    void findAll_shouldReturnUsers() {
        User user1 = new User(1L, "AKA47","Ivan", "ivan@test.com");
        User user2 = new User(2L, "Barby","Anna", "anna@test.com");

        when(repository.findAll()).thenReturn(Arrays.asList(user1, user2));

        List<User> result = service.findAll();
        assertEquals(2, result.size());
    }

    @Test
    void findById_shouldReturnUser() {
        User user = new User(1L, "AKA47","Ivan", "ivan@test.com");
        when(repository.findById(1L)).thenReturn(Optional.of(user));

        User result = service.findById(1L);
        assertEquals("Ivan", result.getName());
    }

    @Test
    void delete_shouldCallRepository() {
        service.delete(1L);
        verify(repository, times(1)).deleteById(1L);
    }
}
