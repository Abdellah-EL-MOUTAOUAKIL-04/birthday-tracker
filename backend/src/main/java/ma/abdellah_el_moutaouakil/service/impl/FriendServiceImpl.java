package ma.abdellah_el_moutaouakil.service.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ma.abdellah_el_moutaouakil.entities.Friend;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.exception.FriendNotFoundException;
import ma.abdellah_el_moutaouakil.exception.UnauthorizedAccessException;
import ma.abdellah_el_moutaouakil.exception.UserNotFoundException;
import ma.abdellah_el_moutaouakil.repository.FriendRepository;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.FriendService;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.List;

@ApplicationScoped
public class FriendServiceImpl implements FriendService {

    @Inject
    FriendRepository friendRepository;

    @Inject
    UserRepository userRepository;

    @Override
    @Transactional
    public Friend addFriend(User user, Friend friend) {
        User existingUser = userRepository.findByIdOptional(user.id)
                .orElseThrow(() -> new UserNotFoundException(user.id));

        friend.user = existingUser;
        friendRepository.persist(friend);

        return friend;
    }

    @Override
    @Transactional
    public List<Friend> getFriendsByUser(Long userId) {
        userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        return friendRepository.findByUserId(userId);
    }

    @Override
    @Transactional
    public List<Friend> getUpcomingBirthdays(Long userId) {
        userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));

        List<Friend> friends = friendRepository.findByUserId(userId);
        LocalDate today = LocalDate.now();

        return friends.stream()
                .sorted((f1, f2) -> {
                    LocalDate nextBirthday1 = getNextBirthday(f1.birthDate, today);
                    LocalDate nextBirthday2 = getNextBirthday(f2.birthDate, today);
                    return nextBirthday1.compareTo(nextBirthday2);
                })
                .toList();
    }

    @Override
    @Transactional
    public boolean deleteFriend(Long friendId, Long userId) {
        Friend friend = friendRepository.findByIdOptional(friendId)
                .orElseThrow(() -> new FriendNotFoundException(friendId));

        if (!friend.user.id.equals(userId)) {
            throw new UnauthorizedAccessException("You can only delete your own friends");
        }

        friendRepository.deleteById(friendId);
        return true;
    }

    private LocalDate getNextBirthday(LocalDate birthDate, LocalDate today) {
        MonthDay birthdayThisYear = MonthDay.of(birthDate.getMonth(), birthDate.getDayOfMonth());
        LocalDate birthdayDateThisYear = birthdayThisYear.atYear(today.getYear());

        if (birthdayDateThisYear.isBefore(today)) {
            return birthdayThisYear.atYear(today.getYear() + 1);
        }

        return birthdayDateThisYear;
    }
}
