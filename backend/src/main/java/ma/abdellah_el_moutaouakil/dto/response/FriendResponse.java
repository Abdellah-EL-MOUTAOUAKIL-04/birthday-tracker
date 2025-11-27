package ma.abdellah_el_moutaouakil.dto.response;

import java.time.LocalDate;

public class FriendResponse {
    public Long id;
    public String firstName;
    public String lastName;
    public LocalDate birthDate;

    public FriendResponse(Long id, String firstName, String lastName, LocalDate birthDate) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
    }
}
