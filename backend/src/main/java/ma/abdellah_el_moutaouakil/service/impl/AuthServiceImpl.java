package ma.abdellah_el_moutaouakil.service.impl;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.exception.InvalidCredentialsException;
import ma.abdellah_el_moutaouakil.service.AuthService;
import ma.abdellah_el_moutaouakil.service.UserService;
import ma.abdellah_el_moutaouakil.service.strategy.AuthenticationStrategy;

import java.util.Optional;

@ApplicationScoped
public class AuthServiceImpl implements AuthService {

    @Inject
    Instance<AuthenticationStrategy> authenticationStrategies;

    @Inject
    UserService userService;

    @Override
    public Optional<User> authenticate(String emailOrUsername, String password) {
        AuthenticationStrategy strategy = authenticationStrategies.stream()
                .filter(s -> s.canHandle(emailOrUsername))
                .findFirst()
                .orElseThrow(InvalidCredentialsException::new);

        Optional<User> userOpt = strategy.findUser(emailOrUsername);

        if (userOpt.isEmpty() || !userService.verifyPassword(password, userOpt.get().password)) {
            throw new InvalidCredentialsException();
        }

        return userOpt;
    }

    @Override
    public User register(User user) {
        return userService.createUser(user);
    }
}
