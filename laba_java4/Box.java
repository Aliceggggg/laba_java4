public class Box<T> {
    private T item;

    public Box() {
        this.item = null;
    }

    public void putItem(T item) {
        if(this.item != null) {
            throw new IllegalStateException("В коробке уже есть предмет!");
        }
        this.item = item;
    }

    public T takeItem() {
        if(this.item == null) {
            throw new IllegalStateException("Коробка пуста!");
        }
        T temp = (T) this.item;
        this.item = null;
        return temp;
    }

    public T getItem() {
        return item;
    }

    public boolean isEmpty() {
        return (this.item != null);
    }

    public T ToString() {
        return this.item;
    }
    
    public static void putPoint(Box<? super Point> box) {
        Point p = new Point(Math.random()*10, Math.random()*10, Math.random()*10);
        box.putItem(p);

        System.out.print("Точка в хранилище: " + p.toString() + "\n");
    }
}