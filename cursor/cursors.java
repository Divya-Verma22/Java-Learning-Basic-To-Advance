package cursor;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class cursors {
    public static void main(String[] args) {
        Vector v1 = new Vector();
        v1.add("A");
        v1.add("B");
        v1.add("r");
v1.add("D");
        Iterator e1 = v1.iterator();
        while(e1.hasNext()) {
            String s1 = (String) e1.next();
            if (s1 == "D") {
                e1.remove();
            } else {
                System.out.println(s1);
            }
        }



    }
}
