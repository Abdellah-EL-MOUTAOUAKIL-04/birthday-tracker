package ma.abdellah_el_moutaouakil.service.impl;

import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.UserService;

import java.util.Optional;

@ApplicationScoped
public class UserServiceImpl implements UserService {

    @Inject
    UserRepository userRepository;

    @Override
    @Transactional
    public User createUser(String username, String email, String password) {
        // Vérifications d'unicité
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }

        // Création avec mot de passe hashé
        User user = new User(username, email, BcryptUtil.bcryptHash(password));
        userRepository.persist(user);

        return user;
    }

    @Override
    public Optional<User> findById(Long userId) {
        return userRepository.findByIdOptional(userId);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
