@FunctionalInterface
public interface Reduction<T> {
    T reduct(T value, T value1);
}
