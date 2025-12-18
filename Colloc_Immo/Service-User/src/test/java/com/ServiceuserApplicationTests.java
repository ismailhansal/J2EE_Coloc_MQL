package com;

import com.locaimmo.serviceuser.domain.dto.user.UserCreateUpdateDto;
import com.locaimmo.serviceuser.domain.entity.Role;
import com.locaimmo.serviceuser.domain.entity.User;
import com.locaimmo.serviceuser.repository.RoleRepository;
import com.locaimmo.serviceuser.repository.UserRepository;
import com.locaimmo.serviceuser.service.impl.ServiceUserImpl;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ServiceUserImplTest {

	private UserRepository userRepository;
	private RoleRepository roleRepository;
	private ServiceUserImpl serviceUser;

	private User user;
	private Role role;

	@BeforeEach
	void setUp() {
		userRepository = mock(UserRepository.class);
		roleRepository = mock(RoleRepository.class);
		serviceUser = new ServiceUserImpl(userRepository, roleRepository);

		user = new User();
		user.setId(1L);
		user.setEmail("test@example.com");

		role = new Role();
		role.setId(1L);

		// Mocks de base
		when(userRepository.findById(1L)).thenReturn(Optional.of(user));
		when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArgument(0));
		when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
		when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
	}

	@Test
	void testCreateUser() {
		User created = serviceUser.createUser(user);
		assertEquals("test@example.com", created.getEmail());
	}

	@Test
	void testGetUserById() {
		User u = serviceUser.getUserById(1L);
		assertNotNull(u);
	}

	@Test
	void testGetAllUsers() {
		when(userRepository.findAll()).thenReturn(Collections.singletonList(user));
		assertEquals(1, serviceUser.getAllUsers().size());
	}

	@Test
	void testUpdateUser() {
		User u = serviceUser.updateUser(1L, user);
		assertEquals("test@example.com", u.getEmail());
	}


	@Test
	void testAddRole() {
		user.getRoles().clear();
		User u = serviceUser.addRole(1L, 1L);
		assertTrue(u.getRoles().contains(role));
	}

	@Test
	void testRemoveRole() {
		user.getRoles().add(role);
		User u = serviceUser.removeRole(1L, 1L);
		assertFalse(u.getRoles().contains(role));
	}
}
