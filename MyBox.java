public class MyBox<T extends Comparable<T>> {
    private T item;

    public void add(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }

    public boolean isEmpty() {
        return item == null;
    }

    public int compareTo(MyBox<T> other) {
        return this.item.compareTo(other.item);
    }

    public static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static <T extends Comparable<T>> T findMax(MyBox<T> box1, MyBox<T> box2) {
        if (box1.get().compareTo(box2.get()) > 0) {
            return box1.get();
        } else {
            return box2.get();
        }
    }
}
