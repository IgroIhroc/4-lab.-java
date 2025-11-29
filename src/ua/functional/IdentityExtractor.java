package ua.functional;

@FunctionalInterface
public interface IdentityExtractor<T> {
    String getIdentity(T obj);
}
