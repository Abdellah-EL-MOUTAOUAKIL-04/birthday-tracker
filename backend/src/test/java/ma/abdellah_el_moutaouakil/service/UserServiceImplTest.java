package ma.abdellah_el_moutaouakil.service;

import io.quarkus.elytron.security.common.BcryptUtil;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.exception.UserAlreadyExistsException;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;

@QuarkusTest
class UserServiceImplTest {

    @Inject
    UserServiceImpl userService;

    @InjectMock
    UserRepository userRepository;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User("testuser", "test@example.com", "password123");
        user.id = 1L;
    }

    @Test
    void testCreateUser_Success() {
        // Given
        Mockito.when(userRepository.existsByUsername(anyString())).thenReturn(false);
        Mockito.when(userRepository.existsByEmail(anyString())).thenReturn(false);

        // When
        User createdUser = userService.createUser(user);

        // Then
        assertNotNull(createdUser);
        assertNotEquals("password123", createdUser.password); // Check if password is hashed
        Mockito.verify(userRepository).persist(any(User.class));
    }

    @Test
    void testCreateUser_UsernameExists() {
        // Given
        Mockito.when(userRepository.existsByUsername("testuser")).thenReturn(true);

        // When & Then
        UserAlreadyExistsException exception = assertThrows(UserAlreadyExistsException.class, () -> {
            userService.createUser(user);
        });
        assertEquals("User with username 'testuser' already exists", exception.getMessage());
    }

    @Test
    void testVerifyPassword_Success() {
        // Given
        String plainPassword = "password123";
        String hashedPassword = BcryptUtil.bcryptHash(plainPassword);

        // When
        boolean matches = userService.verifyPassword(plainPassword, hashedPassword);

        // Then
        assertTrue(matches);
    }

    @Test
    void testVerifyPassword_Failure() {
        // Given
        String plainPassword = "wrongpassword";
        String hashedPassword = BcryptUtil.bcryptHash("password123");

        // When
        boolean matches = userService.verifyPassword(plainPassword, hashedPassword);

        // Then
        assertFalse(matches);
    }
}
