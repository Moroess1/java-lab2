import java.util.ArrayList;
import java.util.List;

public class Name {
    private String lastName;
    private String firstName;
    private String patronymic;

    public Name(String lastName, String firstName, String patronymic) {
        this.lastName = (lastName != null && !lastName.isBlank()) ? lastName.trim() : null;
        this.firstName = (firstName != null && !firstName.isBlank()) ? firstName.trim() : null;
        this.patronymic = (patronymic != null && !patronymic.isBlank()) ? patronymic.trim() : null;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = (lastName != null && !lastName.isBlank()) ? lastName.trim() : null;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = (firstName != null && !firstName.isBlank()) ? firstName.trim() : null;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = (patronymic != null && !patronymic.isBlank()) ? patronymic.trim() : null;
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (lastName != null) parts.add(lastName);
        if (firstName != null) parts.add(firstName);
        if (patronymic != null) parts.add(patronymic);
        return String.join(" ", parts);
    }
}