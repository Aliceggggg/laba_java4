import java.util.List;

public class Metod3 {
    public static <T> T transform(List<T> x, Reduction<T> func, T item) {
        if(x == null || x.isEmpty()) {
            return item;
        }

        T res = item;
        for(T i : x) {
            res = func.reduct(res,i);
        }
        return res;
    }
}
