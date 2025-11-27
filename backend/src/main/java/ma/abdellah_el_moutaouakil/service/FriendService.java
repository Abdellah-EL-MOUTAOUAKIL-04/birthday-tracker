package ma.abdellah_el_moutaouakil.service;

import ma.abdellah_el_moutaouakil.entities.Friend;
import ma.abdellah_el_moutaouakil.entities.User;

import java.util.List;

public interface FriendService {

    /**
     * Ajouter un ami
     */
    Friend addFriend(User user, Friend friend);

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
