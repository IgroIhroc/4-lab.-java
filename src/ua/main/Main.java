package ua.main;

import ua.enums.CoachRole;
import ua.enums.PlayerPosition;
import ua.exceptions.InvalidDataException;
import ua.functional.IdentityExtractor;
import ua.model.*;
import ua.repository.GenericRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        logger.info("Початок роботи програми ЛР4 (Generics та Collections).");

       
        IdentityExtractor<Player> playerId = p -> p.getLastName() + "#" + p.getNumber();
        IdentityExtractor<Coach> coachId = c -> c.getLastName() + ":" + c.getRole();
        IdentityExtractor<Team> teamId = Team::getName;
        IdentityExtractor<Match> matchId = m -> m.getHomeTeam() + "-" + m.getAwayTeam() + "@" + m.getMatchDateTime();
        IdentityExtractor<TrainingSession> sessionId = s -> s.getDate() + "@" + s.getTeamName();

        
        GenericRepository<Player> playerRepo = new GenericRepository<>(playerId);
        GenericRepository<Coach> coachRepo = new GenericRepository<>(coachId);
        GenericRepository<Team> teamRepo = new GenericRepository<>(teamId);

        try {
            
            Player p1 = new Player("Іван", "Петренко", PlayerPosition.FORWARD, 10);
            Player p2 = new Player("Олег", "Мельник", PlayerPosition.MIDFIELDER, 8);
            
            Player duplicatePlayer = new Player("Ігор", "Петренко", PlayerPosition.DEFENDER, 10);

            Coach c1 = new Coach("Андрій", "Коваленко", CoachRole.HEAD_COACH);
            Team t1 = new Team("Динамо", "Футбол");

            Match match = new Match("Динамо", "Шахтар",
                    LocalDateTime.of(2024, 11, 29, 18, 0),
                    "2:1");

            TrainingSession session = new TrainingSession(
                    LocalDate.of(2024, 11, 28),
                    LocalTime.of(18, 0),
                    90,
                    "Динамо"
            );

            playerRepo.add(p1);
            playerRepo.add(p2);

            try {
                playerRepo.add(duplicatePlayer);
            } catch (InvalidDataException e) {
                logger.log(Level.WARNING, "Очікувана помилка при додаванні дубліката гравця: " + e.getMessage());
                System.out.println("Демонстрація дубліката: " + e.getMessage());
            }

            coachRepo.add(c1);
            teamRepo.add(t1);

            String playerIdentity = "Петренко#10";
            Player foundPlayer = playerRepo.findByIdentity(playerIdentity);
            System.out.println("Результат пошуку гравця за identity '" + playerIdentity + "':");
            System.out.println(foundPlayer);

            String coachIdentity = "Коваленко:" + CoachRole.HEAD_COACH;
            Coach foundCoach = coachRepo.findByIdentity(coachIdentity);
            System.out.println("\nРезультат пошуку тренера за identity '" + coachIdentity + "':");
            System.out.println(foundCoach);

            String teamIdentity = "Динамо";
            Team foundTeam = teamRepo.findByIdentity(teamIdentity);
            System.out.println("\nРезультат пошуку команди за identity '" + teamIdentity + "':");
            System.out.println(foundTeam);

            System.out.println("\nДодаткові об'єкти (Match, TrainingSession):");
            System.out.println(match);
            System.out.println(session);

        } catch (InvalidDataException e) {
            logger.log(Level.SEVERE, "Помилка даних при створенні об'єктів: " + e.getMessage(), e);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Несподівана помилка програми", e);
        }

        logger.info("Кінець роботи програми ЛР4.");
    }
}
