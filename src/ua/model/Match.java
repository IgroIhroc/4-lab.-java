package ua.model;

import ua.exceptions.InvalidDataException;

import java.time.LocalDateTime;

public class Match {
    private final String homeTeam;
    private final String awayTeam;
    private final LocalDateTime matchDateTime;
    private final String score;

    public Match(String homeTeam, String awayTeam, LocalDateTime matchDateTime, String score) throws InvalidDataException {
        if (homeTeam == null || homeTeam.isBlank()) {
            throw new InvalidDataException("Назва господарів не може бути порожньою");
        }
        if (awayTeam == null || awayTeam.isBlank()) {
            throw new InvalidDataException("Назва гостей не може бути порожньою");
        }
        if (matchDateTime == null) {
            throw new InvalidDataException("Дата і час матчу не можуть бути порожніми");
        }
        if (score == null || score.isBlank()) {
            throw new InvalidDataException("Рахунок не може бути порожнім");
        }
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.matchDateTime = matchDateTime;
        this.score = score;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public LocalDateTime getMatchDateTime() {
        return matchDateTime;
    }

    public String getScore() {
        return score;
    }

    @Override
    public String toString() {
        return String.format("Матч: %s vs %s, дата і час: %s, рахунок: %s",
                homeTeam, awayTeam, matchDateTime, score);
    }
}
