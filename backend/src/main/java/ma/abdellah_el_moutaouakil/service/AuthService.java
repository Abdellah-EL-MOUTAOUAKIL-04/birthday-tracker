package ma.abdellah_el_moutaouakil.service;

import ma.abdellah_el_moutaouakil.entities.User;

import java.util.Optional;

public interface AuthService {

    /**
     * Authentifier un utilisateur avec email OU username + password
     */
    Optional<User> authenticate(String emailOrUsername, String password);

    /**
     * Enregistrer un nouvel utilisateur
     */
    User register(String username, String email, String password);
}
