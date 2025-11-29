package ua.repository;

import ua.exceptions.InvalidDataException;
import ua.functional.IdentityExtractor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GenericRepository<T> {

    private static final Logger logger = Logger.getLogger(GenericRepository.class.getName());

    private final List<T> items = new ArrayList<>();
    private final IdentityExtractor<T> identityExtractor;

    public GenericRepository(IdentityExtractor<T> identityExtractor) {
        this.identityExtractor = identityExtractor;
    }

    public void add(T item) throws InvalidDataException {
        if (item == null) {
            throw new InvalidDataException("Неможливо додати null-елемент до репозиторію");
        }
        String id = identityExtractor.getIdentity(item);
        if (id == null || id.isBlank()) {
            throw new InvalidDataException("Ідентифікатор елемента не може бути порожнім");
        }
        if (findByIdentity(id) != null) {
            logger.warning("Спроба додати дублікат з identity=" + id);
            throw new InvalidDataException("Елемент з таким identity вже існує: " + id);
        }
        items.add(item);
        logger.info("Додано елемент з identity=" + id);
    }

    public boolean removeByIdentity(String identity) {
        T found = findByIdentity(identity);
        if (found != null) {
            items.remove(found);
            logger.info("Видалено елемент з identity=" + identity);
            return true;
        } else {
            logger.info("Елемент з identity=" + identity + " не знайдено для видалення.");
            return false;
        }
    }

    public List<T> getAll() {
        return Collections.unmodifiableList(items);
    }

    public T findByIdentity(String identity) {
        for (T item : items) {
            String id = identityExtractor.getIdentity(item);
            if (id != null && id.equals(identity)) {
                logger.fine("Знайдено елемент з identity=" + identity);
                return item;
            }
        }
        logger.fine("Елемент з identity=" + identity + " не знайдено.");
        return null;
    }

    public int size() {
        return items.size();
    }
}
