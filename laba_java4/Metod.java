import java.util.ArrayList;
import java.util.List;

public class Metod {
    public static <T, P> List<P> transform(List<T> x, Transformer<T, P> function) {
        if(x == null || x.isEmpty()) {
            return new ArrayList<>();
        }

        List<P> res = new ArrayList<>();
        for (T i : x) {
            res.add(function.apply(i));
        }
        return res;
    }
}
