package collectionframework;

import java.util.ArrayList;
import java.util.Iterator;

public class collection1 {
    public static void main(String[] args) {
        ArrayList l1 = new ArrayList<>(6);
        l1.add("A");
        l1.add("B");
        l1.add("C");
        l1.add(2, "R");
//        System.out.println(l1);
        Iterator g1 = l1.iterator();
        while(g1.hasNext()){
            String s1 = (String)g1.next();
            if(s1!="C"){
                System.out.println(s1);
            }
//            System.out.println(g1.next());
        }


    }
}
