package cursor;

import java.util.ListIterator;
import java.util.Vector;

public class listcursor {
    public static void main(String[] args) {
        Vector v1 = new Vector<>();
        v1.add("A");
        v1.add("b");
        v1.add("c");
        v1.add("d");
        v1.add("e");
        ListIterator l1 = v1.listIterator();
        while(l1.hasNext()){
           String s1 = (String)l1.next();
           if(s1.equals("A")){
               l1.set("C programming");
           } else if (s1.equals("b")) {
               l1.set("c++");

           }
           else if(s1.equals("c")){
               l1.add("python");
           }
           else if(s1.equals("d")){
               l1.remove();
           }

            System.out.println(s1);
        }


        while (l1.hasPrevious()){
            System.out.println(l1.previous());
        }
    }
}
