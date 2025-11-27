package ma.abdellah_el_moutaouakil.service;

import ma.abdellah_el_moutaouakil.entities.Friend;

import java.time.LocalDate;
import java.util.List;

public interface FriendService {

    /**
     * Ajouter un ami
     */
    Friend addFriend(Long userId, String firstName, String lastName, LocalDate birthDate);

    /**
     * Récupérer tous les amis d'un utilisateur
     */
    List<Friend> getFriendsByUser(Long userId);

    /**
     * Récupérer les prochains anniversaires par ordre chronologique
     */
    List<Friend> getUpcomingBirthdays(Long userId);

    /**
     * Supprimer un ami
     */
    boolean deleteFriend(Long friendId, Long userId);
}