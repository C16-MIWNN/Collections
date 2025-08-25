package collections;

/**
 * @author Vincent Velthuizen
 * Purpose for the class
 */
public class MyArrayList<E> implements MyList<E> {
    private static final int DEFAULT_SIZE = 10;
    private E[] array;
    private int size;

    public MyArrayList(int size) {
        array = (E[]) new Object[size];
        size = 0;
    }

    public MyArrayList() {
        this(DEFAULT_SIZE);
    }


    @Override
    public void add(E number) {
        if (size >= array.length) {
            grow();
        }

        array[size] = number;
        size++;
    }

    private void grow() {
        E[] newArray = (E[]) new Object[array.length * 2];
        for (int index = 0; index < array.length; index++) {
            newArray[index] = array[index];
        }
        array = newArray;
    }

    @Override
    public E get(int index) {
        checkBounds(index);

        return array[index];
    }

    private void checkBounds(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException(
                    String.format("%d is out of bounds for a list of size %d", index, size)
            );
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public E remove(int index) {
        checkBounds(index);
        E element = array[index];

        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }

        size--;
        array[size] = null;

        return element;
    }
}
