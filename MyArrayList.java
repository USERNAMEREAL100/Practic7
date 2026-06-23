public class MyArrayList {

    private ArrayNode head;
    private ArrayNode tail;

    private int size;
    private final int blockCapacity;

    public MyArrayList(int blockCapacity) {
        this.blockCapacity = blockCapacity;
        head = new ArrayNode(blockCapacity);
        tail = head;
    }

    // ================= ADD END =================
    public void add(int value) {
        if (tail.isFull()) {
            ArrayNode node = new ArrayNode(blockCapacity);
            tail.next = node;
            node.prev = tail;
            tail = node;
        }

        tail.data[tail.count++] = value;
        size++;
    }

    // ================= GET =================
    public int get(int index) {
        check(index);

        ArrayNode cur = head;

        while (cur != null) {
            if (index < cur.count) {
                return cur.data[index];
            }
            index -= cur.count;
            cur = cur.next;
        }

        throw new IndexOutOfBoundsException();
    }

    // ================= ADD FIRST =================
    public void addFirst(int value) {
        add(0, value);
    }

    // ================= ADD INDEX (FIXED VERSION) =================
    public void add(int index, int value) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();

        if (index == size) {
            add(value);
            return;
        }

        ArrayNode cur = head;

        while (cur != null) {

            if (index <= cur.count) {

                // если есть место — просто вставляем
                if (!cur.isFull()) {
                    shiftRight(cur, index);
                    cur.data[index] = value;
                    cur.count++;
                    size++;
                    return;
                }

                // если нет места — делим блок
                split(cur);

                // после split повторяем вставку
                add(index, value);
                return;
            }

            index -= cur.count;
            cur = cur.next;
        }
    }

    // ================= REMOVE (IMPROVED) =================
    public void remove(int index) {
        check(index);

        ArrayNode cur = head;

        while (cur != null) {

            if (index < cur.count) {

                shiftLeft(cur, index);
                cur.count--;
                size--;

                if (cur.count == 0 && cur != head) {
                    removeNode(cur);
                }

                return;
            }

            index -= cur.count;
            cur = cur.next;
        }
    }

    // ================= HELPERS =================

    private void shiftRight(ArrayNode node, int index) {
        for (int i = node.count; i > index; i--) {
            node.data[i] = node.data[i - 1];
        }
    }

    private void shiftLeft(ArrayNode node, int index) {
        for (int i = index; i < node.count - 1; i++) {
            node.data[i] = node.data[i + 1];
        }
    }

    private void split(ArrayNode node) {
        ArrayNode newNode = new ArrayNode(blockCapacity);

        int mid = node.count / 2;
        int moveCount = node.count - mid;

        for (int i = 0; i < moveCount; i++) {
            newNode.data[i] = node.data[mid + i];
        }

        newNode.count = moveCount;
        node.count = mid;

        newNode.next = node.next;
        if (newNode.next != null) {
            newNode.next.prev = newNode;
        }

        node.next = newNode;
        newNode.prev = node;

        if (node == tail) {
            tail = newNode;
        }
    }

    private void removeNode(ArrayNode node) {
        if (node.prev != null) node.prev.next = node.next;
        if (node.next != null) node.next.prev = node.prev;

        if (node == tail) tail = node.prev;
        if (node == head) head = node.next;
    }

    // ================= META =================
    public int size() {
        return size;
    }

    public int capacity() {
        int cap = 0;
        ArrayNode cur = head;
        while (cur != null) {
            cap += cur.capacity();
            cur = cur.next;
        }
        return cap;
    }

    public void clear() {
        head = new ArrayNode(blockCapacity);
        tail = head;
        size = 0;
    }

    private void check(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
    }
}