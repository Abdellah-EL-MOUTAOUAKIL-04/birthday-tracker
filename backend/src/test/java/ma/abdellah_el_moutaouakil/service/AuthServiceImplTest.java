package ma.abdellah_el_moutaouakil.service;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.exception.InvalidCredentialsException;
import ma.abdellah_el_moutaouakil.service.impl.AuthServiceImpl;
import ma.abdellah_el_moutaouakil.service.strategy.AuthenticationStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class AuthServiceImplTest {

    @Inject
    AuthServiceImpl authService;

    @InjectMock
    UserService userService;

    @Test
    void testAuthenticate_InvalidPassword() {
        // Given
        User user = new User("testuser", "test@example.com", "hashedPassword");
        Mockito.when(userService.findByUsername("testuser")).thenReturn(Optional.of(user));
        Mockito.when(userService.verifyPassword("wrongpassword", "hashedPassword")).thenReturn(false);

        // When & Then
        assertThrows(InvalidCredentialsException.class, () -> {
            authService.authenticate("testuser", "wrongpassword");
        });
    }

    @Test
    void testRegister() {
        // Given
        User user = new User("newuser", "new@example.com", "password");
        User savedUser = new User("newuser", "new@example.com", "hashedPassword");
        savedUser.id = 1L;

        Mockito.when(userService.createUser(user)).thenReturn(savedUser);

        // When
        User result = authService.register(user);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.id);
        Mockito.verify(userService).createUser(user);
    }
}
