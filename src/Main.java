
public class Main {
    public static void main(String[] args) {
        // ArrayList
        MyArrayList<String> arrList = new MyArrayList<>();
        arrList.add("Java");
        arrList.add("C++");
        arrList.add("Python");
        System.out.println("ArrayList size: " + arrList.size());
        System.out.println("Element at 1: " + arrList.get(1));
        arrList.remove(1);
        System.out.println("After remove: " + arrList.get(1));

        // LinkedList
        MyLinkedList<Integer> linkedList = new MyLinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        System.out.println("LinkedList size: " + linkedList.size());
        System.out.println("Element at 1: " + linkedList.get(1));
        linkedList.remove(1);
        System.out.println("After remove, element at 1: " + linkedList.get(1));
    }
}
