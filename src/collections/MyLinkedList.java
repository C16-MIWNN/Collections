package collections;

/**
 * @author Vincent Velthuizen
 * Purpose for the class
 */
public class MyLinkedList<E> implements MyList<E> {

    private Node<E> head;

    @Override
    public void add(E number) {
        Node<E> newNode = new Node<>(number);
        newNode.setNextNode(head);
        head = newNode;
    }

    @Override
    public E get(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException(index + " is out of bounds for this list.");
        }

        Node<E> currentNode = head;
        int remainingSteps = index;

        while (remainingSteps > 0 && currentNode.nextNode != null) {
            currentNode = currentNode.nextNode;
            remainingSteps--;
        }

        if (remainingSteps <= 0) {
            return currentNode.element;
        } else {
            throw new IndexOutOfBoundsException(index + " is out of bounds for this list.");
        }
    }

    @Override
    public int size() {
        if (head == null) {
            return 0;
        }

        int count = 0;
        Node currentNode = head;

        while (currentNode.nextNode != null) {
            currentNode = currentNode.nextNode;
            count++;
        }

        return count;
    }

    @Override
    public E remove(int index) {
        // TODO
        return null;
    }

    private class Node<E> {
        private E element;
        private Node nextNode;

        public Node(E element) {
            this.element = element;
        }

        public void setNextNode(Node nextNode) {
            this.nextNode = nextNode;
        }
    }
}
