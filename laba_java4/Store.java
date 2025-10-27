public class Store<T> {
    private final T thing;

    public Store(T thing) {
        this.thing = thing;
    }

    public Store() {
        this(null);
    }

    public T getThing() {
        return thing;
    }

    public T getThingAlternative(T alternative) {
        if (alternative == null || alternative == "") {
            throw new IllegalStateException("Хранилище пусто и альтернатив нет!");
        }
        if (this.thing == null) {
            return alternative;
        }
        return thing;
    }
}
