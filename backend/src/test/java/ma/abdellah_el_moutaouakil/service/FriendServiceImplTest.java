package ma.abdellah_el_moutaouakil.service;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import ma.abdellah_el_moutaouakil.entities.Friend;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.exception.FriendNotFoundException;
import ma.abdellah_el_moutaouakil.exception.UnauthorizedAccessException;
import ma.abdellah_el_moutaouakil.repository.FriendRepository;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.impl.FriendServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@QuarkusTest
class FriendServiceImplTest {

    @Inject
    FriendServiceImpl friendService;

    @InjectMock
    FriendRepository friendRepository;

    @InjectMock
    UserRepository userRepository;

    private User user;
    private Friend friend;

    @BeforeEach
    void setUp() {
        user = new User("testuser", "test@example.com", "password");
        user.id = 1L;

        friend = new Friend("John", "Doe", LocalDate.of(1990, 5, 15), null);
        friend.id = 1L;
        friend.user = user;
    }

    @Test
    void testAddFriend_Success() {
        // Given
        Mockito.when(userRepository.findByIdOptional(1L)).thenReturn(Optional.of(user));

        // When
        Friend result = friendService.addFriend(user, friend);

        // Then
        assertNotNull(result);
        assertEquals(user, result.user);
        Mockito.verify(friendRepository).persist(any(Friend.class));
    }

    @Test
    void testGetFriendsByUser() {
        // Given
        List<Friend> friends = List.of(friend);
        Mockito.when(userRepository.findByIdOptional(1L)).thenReturn(Optional.of(user));
        Mockito.when(friendRepository.findByUserId(1L)).thenReturn(friends);

        // When
        List<Friend> result = friendService.getFriendsByUser(1L);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John", result.get(0).firstName);
    }

    @Test
    void testDeleteFriend_Success() {
        // Given
        Mockito.when(friendRepository.findByIdOptional(1L)).thenReturn(Optional.of(friend));

        // When
        boolean result = friendService.deleteFriend(1L, 1L);

        // Then
        assertTrue(result);
        Mockito.verify(friendRepository).deleteById(1L);
    }

    @Test
    void testDeleteFriend_Unauthorized() {
        // Given
        Mockito.when(friendRepository.findByIdOptional(1L)).thenReturn(Optional.of(friend));

        // When & Then
        assertThrows(UnauthorizedAccessException.class, () -> {
            friendService.deleteFriend(1L, 999L); // Different user ID
        });
    }

    @Test
    void testDeleteFriend_NotFound() {
        // Given
        Mockito.when(friendRepository.findByIdOptional(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(FriendNotFoundException.class, () -> {
            friendService.deleteFriend(999L, 1L);
        });
    }
}
