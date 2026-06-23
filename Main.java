public class Main {
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList(3);

        System.out.println("add to end:");
        list.add(10);
        list.add(20);
        list.add(30);
        print(list);

        System.out.println("add to beginning:");
        list.addFirst(5);
        print(list);

        System.out.println("add to middle:");
        list.add(2, 15);
        print(list);

        System.out.println("get by index:");
        System.out.println(list.get(0));
        System.out.println(list.get(2));
        System.out.println(list.get(4));

        System.out.println("size and capacity:");
        System.out.println("size = " + list.size());
        System.out.println("capacity = " + list.capacity());

        System.out.println("remove by index:");
        list.remove(2);
        print(list);

        System.out.println("clear:");
        list.clear();
        print(list);
    }

    private static void print(MyArrayList list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
}
