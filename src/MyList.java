import java.util.Arrays;

public class MyList<E> {
    private int size = 0;
    private static final int DEFAULT_CAPACITY = 10;
    private Object elements[];

    public MyList() {
        elements = new Object[DEFAULT_CAPACITY];
    }

    public MyList(int capacity) {
     elements = new Object[capacity];
    }

    public void ensureCapacity (int minCapacity)     {
        if (minCapacity > elements.length) {
            int newSize = elements.length * 2;
            elements = Arrays.copyOf(elements, newSize);
        }
    }

    public void add(int index , E element) {
        ensureCapacity(size + 1);
        for (int i = size ; i > index ; i--) {
            elements[index] = elements[index - 1];
        }
        elements[index] = element;
        size++;
    }
    @SuppressWarnings("unchecked")
    public E get(int i) {
        if (i >= size || i < 0) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size " + i);
        }
        return (E) elements[i];
    }

    // Xóa phần tử tại vị trí index
    @SuppressWarnings("unchecked")
    public E remove(int index) {
        E element = (E) elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[size - 1] = null;
        size--;
        return element;
    }

    // Các phương thức bổ trợ khác
    public int size() { return size; }

    public void clear() {
        for (int i = 0; i < size; i++) elements[i] = null;
        size = 0;
    }
}
