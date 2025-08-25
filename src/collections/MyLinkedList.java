package collections;

/**
 * @author Vincent Velthuizen
 * Purpose for the class
 */
public class MyLinkedList implements MyList {

    private Node head;

    @Override
    public void add(int number) {
        Node newNode = new Node(number);
        newNode.setNextNode(head);
        head = newNode;
    }

    @Override
    public int get(int index) {
        // TODO
        return 0;
    }

    @Override
    public int size() {
        // TODO
        return 0;
    }

    @Override
    public int remove(int index) {
        // TODO
        return 0;
    }

    private class Node {
        private int number;
        private Node nextNode;

        public Node(int number) {
            this.number = number;
        }

        public void setNextNode(Node nextNode) {
            this.nextNode = nextNode;
        }
    }
}
