package ma.abdellah_el_moutaouakil.service.strategy.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.strategy.AuthenticationStrategy;

import java.util.Optional;

@ApplicationScoped
public class UsernameAuthenticationStrategy implements AuthenticationStrategy {

    @Inject
    UserRepository userRepository;

    @Override
    public boolean canHandle(String identifier) {
        // Un username ne contient pas de @
        return identifier != null && !identifier.contains("@");
    }

    @Override
    public Optional<User> findUser(String identifier) {
        return userRepository.findByUsername(identifier);
    }
}
