package ma.abdellah_el_moutaouakil.exception;

public class FriendNotFoundException extends RuntimeException {
    public FriendNotFoundException(Long friendId) {
        super(String.format("Friend with id '%d' not found", friendId));
    }
}
