package ua.model;

import ua.exceptions.InvalidDataException;

public class Team {
    private final String name;
    private final String sportType;

    public Team(String name, String sportType) throws InvalidDataException {
        if (name == null || name.isBlank()) {
            throw new InvalidDataException("Назва команди не може бути порожньою");
        }
        if (sportType == null || sportType.isBlank()) {
            throw new InvalidDataException("Вид спорту не може бути порожнім");
        }
        this.name = name;
        this.sportType = sportType;
    }

    public String getName() {
        return name;
    }

    public String getSportType() {
        return sportType;
    }

    @Override
    public String toString() {
        return String.format("Команда: %s, вид спорту: %s", name, sportType);
    }
}
