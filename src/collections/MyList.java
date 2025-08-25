package collections;

/**
 * @author Vincent Velthuizen
 * Purpose for the class
 */
public interface MyList<E> {

    void add(E number);

    E get(int index);

    int size();

    E remove(int index);
}
