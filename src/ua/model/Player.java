package ua.model;

import ua.enums.PlayerPosition;
import ua.exceptions.InvalidDataException;

public class Player {
    private final String firstName;
    private final String lastName;
    private final PlayerPosition position;
    private final int number;

    public Player(String firstName, String lastName, PlayerPosition position, int number) throws InvalidDataException {
        if (firstName == null || firstName.isBlank()) {
            throw new InvalidDataException("Ім'я гравця не може бути порожнім");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new InvalidDataException("Прізвище гравця не може бути порожнім");
        }
        if (position == null) {
            throw new InvalidDataException("Позиція гравця не може бути порожньою");
        }
        if (number <= 0) {
            throw new InvalidDataException("Номер гравця має бути додатнім");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.number = number;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public PlayerPosition getPosition() {
        return position;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return String.format("Гравець: %s %s, позиція: %s, номер: %d",
                firstName, lastName, position, number);
    }
}
