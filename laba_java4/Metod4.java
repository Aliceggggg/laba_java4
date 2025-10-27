import java.util.*;
import java.util.function.*;

public class Metod4 {
    public static <T, P extends Collection<T>> P collect(List<T> x, Supplier<P> collection, BiConsumer<P, T> func) {
        if (x == null || x.isEmpty()) {
            return collection.get();
        }

        P result = collection.get();
        for (T element : x) {
            func.accept(result, element);
        }
        return result;
    }
}
