package ma.abdellah_el_moutaouakil.service.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ma.abdellah_el_moutaouakil.entities.Friend;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.repository.FriendRepository;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.FriendService;

import java.time.LocalDate;
import java.time.MonthDay;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class FriendServiceImpl implements FriendService {

    @Inject
    FriendRepository friendRepository;

    @Inject
    UserRepository userRepository;

    @Override
    @Transactional
    public Friend addFriend(Long userId, String firstName, String lastName, LocalDate birthDate) {
        User user = userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Friend friend = new Friend(firstName, lastName, birthDate, user);
        friendRepository.persist(friend);

        return friend;
    }

    @Override
    public List<Friend> getFriendsByUser(Long userId) {
        return friendRepository.findByUserId(userId);
    }

    @Override
    public List<Friend> getUpcomingBirthdays(Long userId) {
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
        Optional<Friend> friendOpt = friendRepository.findByIdOptional(friendId);

        if (friendOpt.isPresent() && friendOpt.get().user.id.equals(userId)) {
            friendRepository.deleteById(friendId);
            return true;
        }

        return false;
    }

    /**
     * Calcule la prochaine date d'anniversaire à partir d'aujourd'hui
     */
    private LocalDate getNextBirthday(LocalDate birthDate, LocalDate today) {
        MonthDay birthdayThisYear = MonthDay.of(birthDate.getMonth(), birthDate.getDayOfMonth());
        LocalDate birthdayDateThisYear = birthdayThisYear.atYear(today.getYear());

        // Si l'anniversaire de cette année est passé ou est aujourd'hui, prendre l'année suivante
        if (birthdayDateThisYear.isBefore(today)) {
            return birthdayThisYear.atYear(today.getYear() + 1);
        }

        return birthdayDateThisYear;
    }
}
