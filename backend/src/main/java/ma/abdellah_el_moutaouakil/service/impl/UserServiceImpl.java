package ma.abdellah_el_moutaouakil.service.impl;

import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.exception.UserAlreadyExistsException;
import ma.abdellah_el_moutaouakil.repository.UserRepository;
import ma.abdellah_el_moutaouakil.service.UserService;

import java.util.Optional;

@ApplicationScoped
public class UserServiceImpl implements UserService {

    @Inject
    UserRepository userRepository;

    @Override
    @Transactional
    public User createUser(User user) {
        validateUserUniqueness(user);

        user.password = hashPassword(user.password);

        userRepository.persist(user);
        return user;
    }

    @Override
    public String hashPassword(String plainPassword) {
        return BcryptUtil.bcryptHash(plainPassword);
    }

    @Override
    public boolean verifyPassword(String plainPassword, String hashedPassword) {
        return BcryptUtil.matches(plainPassword, hashedPassword);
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

    private void validateUserUniqueness(User user) {
        if (userRepository.existsByUsername(user.username)) {
            throw new UserAlreadyExistsException("username", user.username);
        }

        if (userRepository.existsByEmail(user.email)) {
            throw new UserAlreadyExistsException("email", user.email);
        }
    }
}
