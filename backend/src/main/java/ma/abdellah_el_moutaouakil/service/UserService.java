package ma.abdellah_el_moutaouakil.service;

import ma.abdellah_el_moutaouakil.entities.User;

import java.util.Optional;

public interface UserService {

    /**
     * Créer un nouvel utilisateur
     */
    User createUser(User user);

    /**
     * Hacher un mot de passe
     */
    String hashPassword(String plainPassword);

    /**
     * Vérifier un mot de passe
     */
    boolean verifyPassword(String plainPassword, String hashedPassword);

    /**
     * Trouver un utilisateur par ID
     */
    Optional<User> findById(Long userId);

    /**
     * Trouver un utilisateur par nom d'utilisateur
     */
    Optional<User> findByUsername(String username);

    /**
     * Vérifier si un utilisateur existe par email
     */
    boolean existsByEmail(String email);

    /**
     * Vérifier si un utilisateur existe par nom d'utilisateur
     */
    boolean existsByUsername(String username);
}
