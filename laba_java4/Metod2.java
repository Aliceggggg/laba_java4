import java.util.ArrayList;
import java.util.List;

public class Metod2 {
    public static <T> List<T> transform(List<T> x, Tester<T> func) {
        if(x == null || x.isEmpty()) {
            return new ArrayList<>();
        }

        List<T> res = new ArrayList<>();
        for(T i : x) {
            if (func.test(i)) {
                res.add(i);
            }
        }
        return res;
    }
}
