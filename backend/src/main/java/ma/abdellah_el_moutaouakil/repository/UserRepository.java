package ma.abdellah_el_moutaouakil.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import ma.abdellah_el_moutaouakil.entities.User;

import java.util.Optional;


@ApplicationScoped
public class UserRepository implements PanacheRepositoryBase<User,Long> {
    public Optional<User> findByUsername(String username) {
        return find("username", username).firstResultOptional();
    }

    public Optional<User> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }

    public boolean existsByEmail(String email) {
        return count("email", email) > 0;
    }

    public boolean existsByUsername(String username) {
        return count("username", username) > 0;
    }
}
