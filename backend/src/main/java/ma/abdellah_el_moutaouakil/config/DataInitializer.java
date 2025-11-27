package ma.abdellah_el_moutaouakil.config;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ma.abdellah_el_moutaouakil.entities.Friend;
import ma.abdellah_el_moutaouakil.entities.User;
import ma.abdellah_el_moutaouakil.service.AuthService;
import ma.abdellah_el_moutaouakil.service.FriendService;
import org.jboss.logging.Logger;

import java.time.LocalDate;

@ApplicationScoped
public class DataInitializer {

    private static final Logger LOG = Logger.getLogger(DataInitializer.class);

    @Inject
    AuthService authService;

    @Inject
    FriendService friendService;

    @Transactional
    public void loadData(@Observes StartupEvent event) {
        // Vérifier si des données existent déjà
        if (User.count() > 0) {
            LOG.info("Database already initialized with " + User.count() + " users");
            return;
        }

        LOG.info("Initializing database with sample data...");

        try {
            // Créer les utilisateurs via le service
            User abdellah = authService.register(new User("abdellah", "abdellah@example.com", "password123"));
            User bob = authService.register(new User("bob", "bob@example.com", "password123"));
            User charlie = authService.register(new User("charlie", "charlie@example.com", "password123"));
            User alice = authService.register(new User("alice", "alice@example.com", "password123"));
            User david = authService.register(new User("david", "david@example.com", "password123"));

            // Créer les amis pour abdellah
            friendService.addFriend(abdellah, new Friend("Jean", "Dupont", LocalDate.of(1990, 5, 15), null));
            friendService.addFriend(abdellah, new Friend("Marie", "Martin", LocalDate.of(1985, 8, 22), null));
            friendService.addFriend(abdellah, new Friend("Pierre", "Durand", LocalDate.of(1992, 12, 10), null));

            // Créer les amis pour bob
            friendService.addFriend(bob, new Friend("Sophie", "Bernard", LocalDate.of(1988, 3, 17), null));
            friendService.addFriend(bob, new Friend("Luc", "Petit", LocalDate.of(1995, 7, 30), null));
            friendService.addFriend(bob, new Friend("Claire", "Moreau", LocalDate.of(1993, 11, 25), null));

            // Créer les amis pour charlie
            friendService.addFriend(charlie, new Friend("Emma", "Leroy", LocalDate.of(1987, 1, 14), null));
            friendService.addFriend(charlie, new Friend("Thomas", "Roux", LocalDate.of(1994, 9, 8), null));

            // Créer les amis pour alice
            friendService.addFriend(alice, new Friend("Julie", "Blanc", LocalDate.of(1991, 4, 20), null));
            friendService.addFriend(alice, new Friend("Nicolas", "Faure", LocalDate.of(1989, 6, 12), null));

            // Créer les amis pour david
            friendService.addFriend(david, new Friend("Camille", "Girard", LocalDate.of(1996, 2, 28), null));

            LOG.info("Database initialized successfully with " + User.count() + " users and " + Friend.count() + " friends");

        } catch (Exception e) {
            LOG.error("Error initializing database: " + e.getMessage(), e);
        }
    }
}
