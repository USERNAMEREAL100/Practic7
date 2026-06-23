public class ArrayNode {

    int[] data;
    int count;

    ArrayNode next;
    ArrayNode prev;

    public ArrayNode(int capacity) {
        data = new int[capacity];
        count = 0;
        next = null;
        prev = null;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int capacity() {
        return data.length;
    }
}