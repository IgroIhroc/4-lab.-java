package ua.tests;

import ua.enums.PlayerPosition;
import ua.exceptions.InvalidDataException;
import ua.functional.IdentityExtractor;
import ua.model.Player;
import ua.repository.GenericRepository;

public class RepositoryTests {

    public static void main(String[] args) throws Exception {
        int passed = 0;
        int failed = 0;

        IdentityExtractor<Player> playerId = p -> p.getLastName() + "#" + p.getNumber();
        GenericRepository<Player> repo = new GenericRepository<>(playerId);

        try {
            Player p1 = new Player("Іван", "Петренко", PlayerPosition.FORWARD, 10);
            repo.add(p1);
            if (repo.size() != 1) {
                throw new AssertionError("Розмір репозиторію має бути 1");
            }
            passed++;
            System.out.println("Тест 1 пройдено (додавання елемента).");
        } catch (Exception e) {
            failed++;
            System.out.println("Тест 1 НЕ пройдено: " + e.getMessage());
        }

        try {
            Player found = repo.findByIdentity("Петренко#10");
            if (found == null) {
                throw new AssertionError("Очікується, що гравець буде знайдений за identity");
            }
            passed++;
            System.out.println("Тест 2 пройдено (пошук за identity).");
        } catch (Exception e) {
            failed++;
            System.out.println("Тест 2 НЕ пройдено: " + e.getMessage());
        }

        try {
            Player duplicate = new Player("Ігор", "Петренко", PlayerPosition.DEFENDER, 10);
            repo.add(duplicate);
            failed++;
            System.out.println("Тест 3 НЕ пройдено: очікувався InvalidDataException при додаванні дубліката.");
        } catch (InvalidDataException e) {
            passed++;
            System.out.println("Тест 3 пройдено (обробка дубліката).");
        } catch (Exception e) {
            failed++;
            System.out.println("Тест 3 НЕ пройдено: " + e.getClass().getSimpleName());
        }

        System.out.println();
        System.out.println("=== РЕЗУЛЬТАТИ ТЕСТІВ ЛР4 ===");
        System.out.printf("Успішно: %d, з помилками: %d%n", passed, failed);
    }
}
