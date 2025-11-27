package ma.abdellah_el_moutaouakil.service.strategy.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.strategy.AuthenticationStrategy;

import java.util.Optional;

@ApplicationScoped
public class EmailAuthenticationStrategy implements AuthenticationStrategy {

    @Inject
    UserRepository userRepository;

    @Override
    public boolean canHandle(String identifier) {
        // Un email contient un @
        return identifier != null && identifier.contains("@");
    }

    @Override
    public Optional<User> findUser(String identifier) {
        return userRepository.findByEmail(identifier);
    }
}
