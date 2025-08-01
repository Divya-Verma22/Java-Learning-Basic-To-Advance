package collectionframework;

import java.util.LinkedList;
import java.util.Stack;

public class collection2 {
    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.addFirst("coding");
        l1.addLast("seekho");
        l1.add(1,"college");
        System.out.println(l1.getFirst());
        System.out.println(l1.getLast());
        System.out.println(l1);
        System.out.println(l1.get(1));
        Stack s1 = new Stack<>();
        s1.push(10);
        s1.push(20);
        s1.push(40);
        s1.pop();
        System.out.println(s1);
        s1.peek();
        System.out.println(s1.peek());
        System.out.println(s1.search(20));

    }
}
