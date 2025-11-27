package ma.abdellah_el_moutaouakil.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long userId) {
        super(String.format("User with id '%d' not found", userId));
    }

    public UserNotFoundException(String identifier) {
        super(String.format("User '%s' not found", identifier));
    }
}
