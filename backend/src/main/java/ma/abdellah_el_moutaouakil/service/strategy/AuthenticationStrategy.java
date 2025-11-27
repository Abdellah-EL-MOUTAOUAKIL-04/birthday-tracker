package ma.abdellah_el_moutaouakil.service.strategy;

import ma.abdellah_el_moutaouakil.entities.User;

import java.util.Optional;

public interface AuthenticationStrategy {
    /**
     * Vérifie si cette stratégie peut gérer le type d'identifiant donné
     */
    boolean canHandle(String identifier);

    /**
     * Trouve l'utilisateur selon la stratégie
     */
    Optional<User> findUser(String identifier);
}
