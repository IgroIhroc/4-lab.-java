package ua.model;

import ua.enums.CoachRole;
import ua.exceptions.InvalidDataException;

public class Coach {
    private final String firstName;
    private final String lastName;
    private final CoachRole role;

    public Coach(String firstName, String lastName, CoachRole role) throws InvalidDataException {
        if (firstName == null || firstName.isBlank()) {
            throw new InvalidDataException("Ім'я тренера не може бути порожнім");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new InvalidDataException("Прізвище тренера не може бути порожнім");
        }
        if (role == null) {
            throw new InvalidDataException("Посада тренера не може бути порожньою");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public CoachRole getRole() {
        return role;
    }

    @Override
    public String toString() {
        return String.format("Тренер: %s %s, посада: %s", firstName, lastName, role);
    }
}
