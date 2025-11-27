package ma.abdellah_el_moutaouakil.service.impl;

import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import ma.abdellah_el_moutaouakil.entities.User;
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
        // Trouve la stratégie appropriée
        AuthenticationStrategy strategy = authenticationStrategies.stream()
                .filter(s -> s.canHandle(emailOrUsername))
                .findFirst()
                .orElse(null);

        if (strategy == null) {
            return Optional.empty();
        }

        // Utilise la stratégie pour trouver l'utilisateur
        Optional<User> userOpt = strategy.findUser(emailOrUsername);

        // Vérifie le mot de passe
        if (userOpt.isPresent() && BcryptUtil.matches(password, userOpt.get().password)) {
            return userOpt;
        }

        return Optional.empty();
    }

    @Override
    public User register(String username, String email, String password) {
        return userService.createUser(username, email, password);
    }
}
