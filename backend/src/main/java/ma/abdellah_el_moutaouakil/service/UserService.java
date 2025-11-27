package ma.abdellah_el_moutaouakil.service;

import ma.abdellah_el_moutaouakil.entities.User;

import java.util.Optional;

public interface UserService {

    /**
     * Créer un nouvel utilisateur
     */
    User createUser(String username, String email, String password);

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