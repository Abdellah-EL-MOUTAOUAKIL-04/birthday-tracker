package ma.abdellah_el_moutaouakil.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import ma.abdellah_el_moutaouakil.entities.Friend;

import java.util.List;

@ApplicationScoped
public class FriendRepository implements PanacheRepositoryBase<Friend,Long> {
    public List<Friend> findByUserId(Long userId) {
        return find("user.id", userId).list();
    }
}
