package ua.model;

import ua.exceptions.InvalidDataException;

import java.time.LocalDate;
import java.time.LocalTime;

public class TrainingSession {
    private final LocalDate date;
    private final LocalTime time;
    private final int durationMinutes;
    private final String teamName;

    public TrainingSession(LocalDate date, LocalTime time, int durationMinutes, String teamName) throws InvalidDataException {
        if (date == null) {
            throw new InvalidDataException("Дата сесії не може бути порожньою");
        }
        if (time == null) {
            throw new InvalidDataException("Час сесії не може бути порожнім");
        }
        if (durationMinutes <= 0) {
            throw new InvalidDataException("Тривалість має бути додатною");
        }
        if (teamName == null || teamName.isBlank()) {
            throw new InvalidDataException("Назва команди не може бути порожньою");
        }
        this.date = date;
        this.time = time;
        this.durationMinutes = durationMinutes;
        this.teamName = teamName;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getTeamName() {
        return teamName;
    }

    @Override
    public String toString() {
        return String.format("Навчальна сесія: %s %s, тривалість: %d хв, команда: %s",
                date, time, durationMinutes, teamName);
    }
}
